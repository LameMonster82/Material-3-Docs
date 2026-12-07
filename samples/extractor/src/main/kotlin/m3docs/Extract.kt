package m3docs

import org.jetbrains.kotlin.cli.jvm.compiler.EnvironmentConfigFiles
import org.jetbrains.kotlin.cli.jvm.compiler.KotlinCoreEnvironment
import org.jetbrains.kotlin.com.intellij.openapi.util.Disposer
import org.jetbrains.kotlin.com.intellij.psi.PsiElement
import org.jetbrains.kotlin.com.intellij.psi.util.PsiTreeUtil
import org.jetbrains.kotlin.config.CommonConfigurationKeys
import org.jetbrains.kotlin.config.CompilerConfiguration
import org.jetbrains.kotlin.lexer.KtTokens
import org.jetbrains.kotlin.psi.*
import org.jetbrains.kotlin.psi.psiUtil.collectDescendantsOfType
import java.io.File
import java.util.zip.ZipFile

/** One library whose sources jar we read from the local Gradle cache. */
/** repo: where older versions are downloaded from for the "Since" labels (androidx libraries are on Google Maven). */
data class Lib(
    val id: String, val group: String, val artifact: String, val version: String, val primary: Boolean = false,
    val repo: String = "https://repo1.maven.org/maven2",
)

val LIBS = listOf(
    Lib("material3", "org.jetbrains.compose.material3", "material3", "1.13.0", primary = true),
    Lib("foundation", "org.jetbrains.compose.foundation", "foundation", "1.13.0"),
    Lib("foundation-layout", "org.jetbrains.compose.foundation", "foundation-layout", "1.13.0"),
    Lib("ui", "org.jetbrains.compose.ui", "ui", "1.13.0"),
    Lib("ui-graphics", "org.jetbrains.compose.ui", "ui-graphics", "1.13.0"),
    Lib("ui-unit", "org.jetbrains.compose.ui", "ui-unit", "1.13.0"),
    Lib("ui-text", "org.jetbrains.compose.ui", "ui-text", "1.13.0"),
    Lib("ui-geometry", "org.jetbrains.compose.ui", "ui-geometry", "1.13.0"),
    // The CMP runtime sources jar only redirects to androidx, so read androidx directly.
    Lib("runtime", "androidx.compose.runtime", "runtime", "1.13.0", repo = "https://dl.google.com/android/maven2"),
    Lib("animation-core", "org.jetbrains.compose.animation", "animation-core", "1.13.0"),
    Lib("graphics-shapes", "androidx.graphics", "graphics-shapes", "1.1.0", repo = "https://dl.google.com/android/maven2"),
    // Adaptive layouts: documented like material3 (every declaration gets a page).
    Lib("adaptive", "org.jetbrains.compose.material3.adaptive", "adaptive", "1.4.0-alpha01", primary = true),
    Lib("adaptive-layout", "org.jetbrains.compose.material3.adaptive", "adaptive-layout", "1.4.0-alpha01", primary = true),
    Lib("adaptive-navigation", "org.jetbrains.compose.material3.adaptive", "adaptive-navigation", "1.4.0-alpha01", primary = true),
    // The CMP window-core sources jar is empty; read androidx.
    Lib("window-core", "androidx.window", "window-core", "1.5.1", repo = "https://dl.google.com/android/maven2"),
    // Navigation 3: documented like material3. The CMP runtime sources jar is empty; read androidx.
    Lib("navigation3-runtime", "androidx.navigation3", "navigation3-runtime", "1.2.0", primary = true, repo = "https://dl.google.com/android/maven2"),
    Lib("navigation3-ui", "org.jetbrains.androidx.navigation3", "navigation3-ui", "1.2.0", primary = true),
    Lib("adaptive-navigation3", "org.jetbrains.compose.material3.adaptive", "adaptive-navigation3", "1.4.0-alpha01", primary = true),
    // Lifecycle and ViewModel: the CMP sources jars are empty; read androidx (same API and version numbers).
    Lib("lifecycle-viewmodel", "androidx.lifecycle", "lifecycle-viewmodel", "2.11.0", primary = true, repo = "https://dl.google.com/android/maven2"),
    Lib("lifecycle-viewmodel-compose", "androidx.lifecycle", "lifecycle-viewmodel-compose", "2.11.0", primary = true, repo = "https://dl.google.com/android/maven2"),
    Lib("lifecycle-runtime-compose", "androidx.lifecycle", "lifecycle-runtime-compose", "2.11.0", primary = true, repo = "https://dl.google.com/android/maven2"),
    Lib("lifecycle-viewmodel-savedstate", "androidx.lifecycle", "lifecycle-viewmodel-savedstate", "2.11.0", primary = true, repo = "https://dl.google.com/android/maven2"),
    Lib("lifecycle-viewmodel-navigation3", "androidx.lifecycle", "lifecycle-viewmodel-navigation3", "2.11.0", primary = true, repo = "https://dl.google.com/android/maven2"),
)

fun findSourcesJar(lib: Lib): File {
    val dir = File(System.getProperty("user.home"), ".gradle/caches/modules-2/files-2.1/${lib.group}/${lib.artifact}/${lib.version}")
    val name = "${lib.artifact}-${lib.version}-sources.jar"
    dir.walk().firstOrNull { it.name == name }?.let { return it }
    // Not in the Gradle cache (IDEs download sources only on demand): fetch it from the library's repository.
    val cached = File(".cache/sources", name)
    if (!cached.exists()) {
        cached.parentFile.mkdirs()
        val url = "${lib.repo}/${lib.group.replace('.', '/')}/${lib.artifact}/${lib.version}/$name"
        println("Downloading $url")
        java.net.URI(url).toURL().openStream().use { input -> cached.outputStream().use { input.copyTo(it) } }
    }
    return cached
}

/**
 * Types the source does not spell out and we cannot infer from the expression.
 * Key: fq name, or fq name + "/" + param count for functions. `*` matches any member.
 */
val TYPE_HINTS = mapOf(
    "androidx.compose.material3.MaterialShapes.*" to "RoundedPolygon",
    "androidx.compose.material3.ButtonDefaults.shapes/0" to "ButtonShapes",
)

fun typeHint(fq: String, arity: Int?): String? =
    TYPE_HINTS[if (arity != null) "$fq/$arity" else fq]
        ?: TYPE_HINTS[fq.substringBeforeLast('.') + ".*"]

/**
 * Guesses the type of an expression body: `RoundedCornerShape(x)` -> RoundedCornerShape, `4.dp` -> Dp.
 * Returns "?name" when the answer depends on another declaration called `name` (looked up later).
 */
fun inferType(e: KtExpression?): String? {
    var x = e ?: return null
    if (x is KtParenthesizedExpression) x = x.expression ?: return null
    if (x is KtIfExpression) return inferType(x.then?.let { (it as? KtBlockExpression)?.statements?.lastOrNull() ?: it })
    if (x is KtDotQualifiedExpression) {
        val sel = x.selectorExpression
        when (sel?.text) {
            "dp" -> return "Dp"
            "sp", "em" -> return "TextUnit"
        }
        // `ShapeDefaults.CornerFull` -> look up by "ShapeDefaults.CornerFull" first.
        val recv = x.receiverExpression
        if (sel is KtNameReferenceExpression && recv is KtNameReferenceExpression &&
            recv.getReferencedName().firstOrNull()?.isUpperCase() == true
        ) return "?" + recv.getReferencedName() + "." + sel.getReferencedName()
        x = sel ?: return null
    }
    if (x is KtBinaryExpression && x.operationToken == KtTokens.ELVIS) return inferType(x.left)
    if (x is KtCallExpression) {
        val callee = x.calleeExpression?.text ?: return null
        return if (callee.firstOrNull()?.isUpperCase() == true) callee else "?$callee"
    }
    if (x is KtNameReferenceExpression) return "?" + x.getReferencedName()
    return when (x) {
        is KtStringTemplateExpression -> "String"
        is KtConstantExpression -> when {
            x.text == "true" || x.text == "false" -> "Boolean"
            x.text.endsWith("f") || x.text.endsWith("F") -> "Float"
            x.text.contains('.') -> "Double"
            else -> "Int"
        }
        else -> null
    }
}

/** A declaration, stored as an ordered map so it serialises straight to JSON. */
typealias Decl = MutableMap<String, Any?>

class FileCtx(val pkg: String, val imports: Map<String, String>, val starImports: List<String>)

class Extractor(private val psi: KtPsiFactory) {
    val decls = mutableListOf<Decl>()

    /** Refs waiting for resolution: decl, simple name, candidate fq names. */
    private val pending = mutableListOf<Triple<Decl, String, List<String>>>()

    /** Types we must look up by name later: decl, field ("type"/"returns"), name, file context. */
    private val deferred = mutableListOf<Deferred>()
    class Deferred(val decl: Decl, val field: String, val name: String, val ctx: FileCtx)

    /** Every property/function by simple name -> types seen, including private and internal ones. */
    private val nameIndex = mutableMapOf<String, MutableSet<String>>()

    fun readLib(lib: Lib, jarFile: File? = null) {
        val jar = jarFile ?: findSourcesJar(lib)
        ZipFile(jar).use { zip ->
            val all = zip.entries().toList().filter { !it.isDirectory && it.name.endsWith(".kt") }
            val common = all.filter { it.name.startsWith("commonMain/") }
            for (entry in common.ifEmpty { all }) {
                val text = zip.getInputStream(entry).readBytes().toString(Charsets.UTF_8).replace("\r\n", "\n")
                val file = psi.createFile(entry.name.substringAfterLast('/'), text)
                indexNames(file)
                // internal/ and tokens/ are implementation details: indexed for type lookup, not documented.
                if ("/internal/" in entry.name || "/tokens/" in entry.name) continue
                readFile(lib, entry.name, file)
            }
        }
    }

    private fun indexNames(file: KtFile) {
        file.collectDescendantsOfType<KtCallableDeclaration>().forEach { c ->
            val isCtorParam = c is KtParameter && c.parent?.parent is KtPrimaryConstructor
            if (c !is KtProperty && c !is KtNamedFunction && !isCtorParam) return@forEach
            val name = c.name ?: return@forEach
            val t = c.typeReference?.text?.let(::norm)
                ?: inferType((c as? KtProperty)?.let { it.initializer ?: it.getter?.bodyExpression }
                    ?: (c as? KtNamedFunction)?.takeIf { !it.hasBlockBody() }?.bodyExpression)
                ?: return@forEach
            nameIndex.getOrPut(name) { mutableSetOf() } += t
            var owner = PsiTreeUtil.getParentOfType(c, KtClassOrObject::class.java)
            if (owner is KtObjectDeclaration && owner.isCompanion()) owner = PsiTreeUtil.getParentOfType(owner, KtClassOrObject::class.java)
            owner?.name?.let { nameIndex.getOrPut("$it.$name") { mutableSetOf() } += t }
        }
    }

    /** Follows "?name" chains through the index until a single concrete type is found. */
    private fun lookup(name: String, depth: Int = 0): String? {
        if (depth > 6) return null
        val entry = nameIndex[name] ?: if ('.' in name) return lookup(name.substringAfterLast('.'), depth + 1) else return null
        val types = entry.mapNotNull { if (it.startsWith("?")) lookup(it.drop(1), depth + 1) else it }.toSet()
        return types.singleOrNull()
    }

    /** Sets `decl[field]` from a guess; "?name" guesses are resolved in [resolve]. */
    private fun guess(decl: Decl, field: String, t: String?, refs: MutableSet<String>, ctx: FileCtx) {
        when {
            t == null -> {}
            t.startsWith("?") -> deferred += Deferred(decl, field, t.drop(1), ctx)
            else -> { decl[field] = t; decl["${field}Inferred"] = true; refs += t.substringBefore('<').substringBefore('?') }
        }
    }

    private fun readFile(lib: Lib, path: String, file: KtFile) {
        val pkg = file.packageFqName.asString()
        val imports = mutableMapOf<String, String>()
        val stars = mutableListOf<String>()
        for (imp in file.importDirectives) {
            val fq = imp.importedFqName?.asString() ?: continue
            if (imp.isAllUnder) stars += fq else imports[imp.aliasName ?: fq.substringAfterLast('.')] = fq
        }
        val ctx = FileCtx(pkg, imports, stars)
        val base = mapOf("lib" to lib.id, "primary" to lib.primary, "file" to path)
        for (d in file.declarations) readDecl(d, ctx, base, parent = null)
    }

    private fun isPublic(d: KtModifierListOwner): Boolean =
        !d.hasModifier(KtTokens.PRIVATE_KEYWORD) && !d.hasModifier(KtTokens.INTERNAL_KEYWORD) &&
            !d.hasModifier(KtTokens.PROTECTED_KEYWORD) && !d.hasModifier(KtTokens.ACTUAL_KEYWORD) &&
            !d.hasModifier(KtTokens.OVERRIDE_KEYWORD)

    private fun annotations(d: KtAnnotated) = d.annotationEntries.mapNotNull { it.shortName?.asString() }

    /** Returns (hidden, message). message is null when not deprecated. */
    private fun deprecation(d: KtAnnotated): Pair<Boolean, String?> {
        val e = d.annotationEntries.firstOrNull { it.shortName?.asString() == "Deprecated" } ?: return false to null
        val hidden = e.valueArguments.any { it.getArgumentExpression()?.text?.contains("HIDDEN") == true }
        val msg = e.valueArguments.firstOrNull()?.getArgumentExpression()?.text
            ?.replace(Regex("\"\\s*\\+\\s*\""), "")?.trim('"')
        return hidden to (msg ?: "")
    }

    private fun base(out: Decl, base: Map<String, Any?>, ctx: FileCtx, parentFq: String?) {
        out.putAll(base)
        out["pkg"] = ctx.pkg
        out["parent"] = parentFq
    }

    private fun readDecl(d: KtDeclaration, ctx: FileCtx, base: Map<String, Any?>, parent: Decl?) {
        if (!isPublic(d)) return
        val (hidden, deprecated) = deprecation(d)
        if (hidden) return
        val anns = annotations(d)
        if (anns.any { it.startsWith("Internal") }) return

        val parentFq = parent?.get("fq") as String?
        val owner = parentFq ?: ctx.pkg
        val out: Decl = linkedMapOf()
        base(out, base, ctx, parentFq)
        val refs = mutableSetOf<String>()

        when (d) {
            is KtClassOrObject -> {
                val name = d.name ?: return
                // Companion members are attached to the owning class directly.
                if (d is KtObjectDeclaration && d.isCompanion() && parent != null) {
                    parent["hasCompanion"] = true
                    d.declarations.forEach { readDecl(it, ctx, base, parent) }
                    return
                }
                out["kind"] = when {
                    d is KtObjectDeclaration -> "object"
                    d is KtClass && d.isInterface() -> "interface"
                    d is KtClass && d.isEnum() -> "enum"
                    d is KtClass && d.isAnnotation() -> "annotation"
                    else -> "class"
                }
                out["name"] = name
                out["fq"] = "$owner.$name"
                val mods = d.modifierList?.text?.split(Regex("\\s+")).orEmpty()
                out["modifiers"] = listOf("sealed", "abstract", "open", "data", "value", "fun", "expect").filter { it in mods }
                out["typeParams"] = d.typeParameters.map { it.text }
                out["supertypes"] = d.superTypeListEntries.map { st ->
                    st.typeReference?.let { collectTypeRefs(it, refs) }
                    norm(st.typeReference?.text ?: st.text)
                }
                if (d is KtClass) {
                    val ctor = d.primaryConstructor
                    if (ctor != null && isPublic(ctor) && !d.isInterface() && !deprecation(ctor).first) {
                        out["ctor"] = params(ctor.valueParameters, refs)
                    }
                    val secondary = d.secondaryConstructors
                        .filter { isPublic(it) && !deprecation(it).first }
                        .map { params(it.valueParameters, refs) }
                    if (secondary.isNotEmpty()) out["ctors2"] = secondary
                    if (d.isEnum()) out["entries"] = d.declarations.filterIsInstance<KtEnumEntry>().mapNotNull { it.name }
                }
                finish(out, d, anns, deprecated, refs, ctx)
                for (m in d.declarations) if (m !is KtEnumEntry) readDecl(m, ctx, base, out)
                // Public `val`s declared in the primary constructor are members too.
                if (d is KtClass) {
                    d.primaryConstructor?.valueParameters?.filter { it.hasValOrVar() && isPublic(it) }?.forEach { p ->
                        val m: Decl = linkedMapOf()
                        base(m, base, ctx, out["fq"] as String)
                        m["kind"] = "property"
                        m["name"] = p.name
                        m["fq"] = "${out["fq"]}.${p.name}"
                        val r = mutableSetOf<String>()
                        p.typeReference?.let { collectTypeRefs(it, r) }
                        m["type"] = norm(p.typeReference?.text ?: "")
                        m["fromConstructor"] = true
                        finish(m, p, annotations(p), null, r, ctx)
                    }
                }
            }

            is KtNamedFunction -> {
                val name = d.name ?: return
                out["kind"] = "function"
                out["name"] = name
                out["fq"] = "$owner.$name"
                out["typeParams"] = d.typeParameters.map { it.text }
                d.receiverTypeReference?.let { out["receiver"] = norm(it.text); collectTypeRefs(it, refs) }
                out["params"] = params(d.valueParameters, refs)
                val rt = d.typeReference
                when {
                    rt != null -> { collectTypeRefs(rt, refs); out["returns"] = norm(rt.text) }
                    d.hasBlockBody() -> out["returns"] = "Unit"
                    // `@Composable fun HorizontalDivider() = Canvas(...)`: UI composables return Unit.
                    "Composable" in anns && name.first().isUpperCase() -> out["returns"] = "Unit"
                    else -> guess(out, "returns", typeHint(out["fq"] as String, d.valueParameters.size)
                        ?: inferType(d.bodyExpression), refs, ctx)
                }
                out["composable"] = "Composable" in anns
                out["modifiers"] = listOf(
                    "inline" to KtTokens.INLINE_KEYWORD, "infix" to KtTokens.INFIX_KEYWORD,
                    "operator" to KtTokens.OPERATOR_KEYWORD, "expect" to KtTokens.EXPECT_KEYWORD,
                ).filter { d.hasModifier(it.second) }.map { it.first }
                finish(out, d, anns, deprecated, refs, ctx)
            }

            is KtProperty -> {
                val name = d.name ?: return
                out["kind"] = "property"
                out["name"] = name
                out["fq"] = "$owner.$name"
                d.receiverTypeReference?.let { out["receiver"] = norm(it.text); collectTypeRefs(it, refs) }
                val pt = d.typeReference
                if (pt != null) { collectTypeRefs(pt, refs); out["type"] = norm(pt.text) }
                else guess(out, "type", typeHint(out["fq"] as String, null)
                    ?: inferType(d.initializer ?: d.getter?.bodyExpression), refs, ctx)
                out["const"] = d.hasModifier(KtTokens.CONST_KEYWORD)
                out["composable"] = "Composable" in anns ||
                    d.getter?.annotationEntries?.any { it.shortName?.asString() == "Composable" } == true
                val valueExpr = d.initializer ?: d.getter?.bodyExpression
                if (valueExpr != null && valueExpr.text.length <= 200) {
                    out["value"] = norm(valueExpr.text)
                    collectExprRefs(valueExpr, refs)
                }
                finish(out, d, anns, deprecated, refs, ctx)
            }

            is KtTypeAlias -> {
                val name = d.name ?: return
                out["kind"] = "typealias"
                out["name"] = name
                out["fq"] = "$owner.$name"
                out["type"] = d.getTypeReference()?.let { collectTypeRefs(it, refs); norm(it.text) }
                finish(out, d, anns, deprecated, refs, ctx)
            }

            else -> return
        }
    }

    private fun params(ps: List<KtParameter>, refs: MutableSet<String>) = ps.map { p ->
        p.typeReference?.let { collectTypeRefs(it, refs) }
        p.defaultValue?.let { collectExprRefs(it, refs) }
        linkedMapOf(
            "name" to p.name,
            "type" to norm(p.typeReference?.text ?: ""),
            "default" to p.defaultValue?.let { norm(it.text) },
            "vararg" to p.isVarArg,
        )
    }

    /** Collects the first segment of every type name: `ButtonDefaults.X` -> ButtonDefaults. */
    private fun collectTypeRefs(t: PsiElement, refs: MutableSet<String>) {
        t.collectDescendantsOfType<KtUserType>().forEach { ut ->
            if (ut.qualifier == null) ut.referencedName?.let { refs += it }
        }
    }

    /** Collects capitalised names in expressions, e.g. `ButtonDefaults.shape`, `RoundedCornerShape(8.dp)`. */
    private fun collectExprRefs(e: PsiElement, refs: MutableSet<String>) {
        e.collectDescendantsOfType<KtNameReferenceExpression>().forEach { r ->
            val n = r.getReferencedName()
            val p = r.parent
            val isHead = p !is KtQualifiedExpression || p.receiverExpression == r
            if (isHead && n.firstOrNull()?.isUpperCase() == true) refs += n
        }
        collectTypeRefs(e, refs)
    }

    private fun finish(out: Decl, d: KtDeclaration, anns: List<String>, deprecated: String?, refs: Set<String>, ctx: FileCtx) {
        out["experimental"] = anns.filter { it.startsWith("Experimental") && it.endsWith("Api") }
        out["annotations"] = anns.filter { it != "Composable" && it != "Deprecated" }
        if (deprecated != null) out["deprecated"] = deprecated.ifEmpty { "Deprecated" }
        d.docComment?.let { out.putAll(parseKdoc(it.text)) }
        out["line"] = d.containingFile.text.substring(0, d.textOffset).count { it == '\n' } + 1
        decls += out
        addRefs(out, refs, ctx)
    }

    private fun addRefs(out: Decl, refs: Set<String>, ctx: FileCtx) {
        for (r in refs) {
            val candidates = buildList {
                ctx.imports[r]?.let { add(it) }
                (out["parent"] as String?)?.let { add("$it.$r") }
                add("${ctx.pkg}.$r")
                ctx.starImports.forEach { add("$it.$r") }
            }
            pending += Triple(out, r, candidates)
        }
    }

    /** Resolve simple names to declarations we know about. Unknown names (kotlin.*, etc.) are dropped. */
    fun resolve() {
        for (d in deferred) {
            val t = lookup(d.name) ?: continue
            d.decl[d.field] = t
            d.decl["${d.field}Inferred"] = true
            addRefs(d.decl, setOf(t.substringBefore('<').substringBefore('?')), d.ctx)
        }
        val known = decls.mapNotNull { it["fq"] as String? }.toSet()
        for ((decl, name, cands) in pending) {
            val fq = cands.firstOrNull { it in known } ?: continue
            @Suppress("UNCHECKED_CAST")
            (decl.getOrPut("refs") { linkedMapOf<String, String>() } as MutableMap<String, String>)[name] = fq
        }
    }
}

fun norm(s: String) = s.replace(Regex("\\s+"), " ")
    .replace("( ", "(").replace(" )", ")").replace(", )", ")").replace(",)", ")").trim()

/** Splits a KDoc block into a description and @param / @property texts. */
fun parseKdoc(raw: String): Map<String, Any?> {
    val lines = raw.removePrefix("/**").removeSuffix("*/").lines()
        .map { it.trim().removePrefix("*").removePrefix(" ") }
    val desc = StringBuilder()
    val params = linkedMapOf<String, String>()
    var current: String? = null
    val skip = "\u0000"
    for (line in lines) {
        val tag = Regex("^@(param|property)\\s+(\\S+)\\s*(.*)").find(line)
        when {
            tag != null -> { current = tag.groupValues[2]; params[current] = tag.groupValues[3] }
            line.startsWith("@") -> current = skip
            current == null -> desc.appendLine(line)
            current != skip -> params[current] = (params[current] + " " + line).trim()
        }
    }
    params.replaceAll { _, v -> v.replace(Regex("\\s+"), " ") }
    return mapOf("doc" to desc.toString().trim(), "paramDocs" to params)
}

fun toJson(v: Any?, sb: StringBuilder = StringBuilder(), indent: String = ""): StringBuilder {
    when (v) {
        null -> sb.append("null")
        is String -> {
            sb.append('"')
            for (c in v) when (c) {
                '"' -> sb.append("\\\"")
                '\\' -> sb.append("\\\\")
                '\n' -> sb.append("\\n")
                '\r' -> {}
                '\t' -> sb.append("\\t")
                else -> if (c < ' ') sb.append("\\u%04x".format(c.code)) else sb.append(c)
            }
            sb.append('"')
        }
        is Boolean, is Number -> sb.append(v.toString())
        is Map<*, *> -> {
            // Drop empty / false / null values to keep the file small.
            val entries = v.entries.filter { (_, x) ->
                x != null && x != false && x != "" && !(x is Collection<*> && x.isEmpty()) && !(x is Map<*, *> && x.isEmpty())
            }
            if (entries.isEmpty()) return sb.append("{}")
            sb.append("{")
            entries.forEachIndexed { i, (k, x) ->
                if (i > 0) sb.append(",")
                sb.append("\n$indent  ")
                toJson(k.toString(), sb)
                sb.append(": ")
                toJson(x, sb, "$indent  ")
            }
            sb.append("\n$indent}")
        }
        is Collection<*> -> {
            sb.append("[")
            if (v.all { it is String }) {
                v.forEachIndexed { i, x -> if (i > 0) sb.append(", "); toJson(x, sb) }
            } else {
                v.forEachIndexed { i, x -> if (i > 0) sb.append(","); sb.append("\n$indent  "); toJson(x, sb, "$indent  ") }
                sb.append("\n$indent")
            }
            sb.append("]")
        }
        else -> toJson(v.toString(), sb)
    }
    return sb
}

fun main(args: Array<String>) {
    if (args.firstOrNull() == "--since") return sinceMain()
    val out = File(args.getOrElse(0) { "api/material3.json" })
    val disposable = Disposer.newDisposable()
    val config = CompilerConfiguration()
    config.put(CommonConfigurationKeys.MODULE_NAME, "m3docs")
    config.put(org.jetbrains.kotlin.cli.FrontendConfigurationKeys.EXTENSIONS_STORAGE,
        org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar.ExtensionStorage())
    val env = KotlinCoreEnvironment.createForProduction(disposable, config, EnvironmentConfigFiles.JVM_CONFIG_FILES)
    val ex = Extractor(KtPsiFactory(env.project, markGenerated = false))
    for (lib in LIBS) {
        val before = ex.decls.size
        ex.readLib(lib)
        println("${lib.id.padEnd(18)} ${ex.decls.size - before} declarations")
    }
    ex.resolve()
    val unknown = ex.decls.filter {
        it["primary"] == true && ((it["kind"] == "function" && it["returns"] == null) || (it["kind"] == "property" && it["type"] == null))
    }
    if (unknown.isNotEmpty()) {
        println("Unknown types (${unknown.size}), add to TYPE_HINTS if they matter:")
        unknown.take(40).forEach { println("  ${it["fq"]}") }
    }
    val doc = linkedMapOf(
        "generated" to java.time.LocalDate.now().toString(),
        "libraries" to LIBS.map { linkedMapOf("id" to it.id, "coords" to "${it.group}:${it.artifact}:${it.version}", "primary" to it.primary) },
        "decls" to ex.decls,
    )
    out.absoluteFile.parentFile.mkdirs()
    out.writeText(toJson(doc).toString() + "\n")
    println("Wrote ${ex.decls.size} declarations to ${out.absolutePath}")
    Disposer.dispose(disposable)
}

/* ------------------------------------------------------------------ */
/* "Since" data: which names exist in older releases                  */
/* ------------------------------------------------------------------ */

/** Older releases to compare with. The first one is the baseline: what it has gets no "since" label. */
val SINCE_VERSIONS = mapOf(
    "material3" to listOf("1.7.3", "1.8.2", "1.9.0", "1.10.0-alpha05", "1.11.0-alpha07", "1.12.0-alpha03"),
    "foundation" to listOf("1.7.3", "1.8.2", "1.9.3", "1.10.3", "1.11.1", "1.12.2"),
    "foundation-layout" to listOf("1.7.3", "1.8.2", "1.9.3", "1.10.3", "1.11.1", "1.12.2"),
    "ui" to listOf("1.7.3", "1.8.2", "1.9.3", "1.10.3", "1.11.1", "1.12.2"),
    "adaptive" to listOf("1.0.1", "1.1.2", "1.2.0", "1.3.0"),
    "adaptive-layout" to listOf("1.0.1", "1.1.2", "1.2.0", "1.3.0"),
    "adaptive-navigation" to listOf("1.0.1", "1.1.2", "1.2.0", "1.3.0"),
    // Navigation 3: 1.0 of the CMP UI library was only released as alphas, so 1.1 is its baseline.
    "navigation3-runtime" to listOf("1.0.1", "1.1.7"),
    "navigation3-ui" to listOf("1.1.2"),
    // Lifecycle 2.8 (2024) is the baseline.
    "lifecycle-viewmodel" to listOf("2.8.7", "2.9.4", "2.10.0"),
    "lifecycle-viewmodel-compose" to listOf("2.8.7", "2.9.4", "2.10.0"),
    "lifecycle-runtime-compose" to listOf("2.8.7", "2.9.4", "2.10.0"),
    "lifecycle-viewmodel-savedstate" to listOf("2.8.7", "2.9.4", "2.10.0"),
    "lifecycle-viewmodel-navigation3" to listOf("2.10.0"),
)

/** Keys of a declaration list: "fq" for each declaration, "fq(param" for each parameter,
 *  and "fq{a,b,c}" (sorted parameter names) for each function overload. */
fun keysOf(decls: List<Decl>): Set<String> {
    val keys = sortedSetOf<String>()
    for (d in decls) {
        val fq = d["fq"] as? String ?: continue
        keys += fq
        @Suppress("UNCHECKED_CAST")
        for (list in listOf(d["params"], d["ctor"])) (list as? List<Map<String, Any?>>)?.forEach { keys += "$fq(${it["name"]}" }
        @Suppress("UNCHECKED_CAST")
        (d["params"] as? List<Map<String, Any?>>)?.let { ps -> keys += "$fq{" + ps.map { it["name"] }.sortedBy { it.toString() }.joinToString(",") + "}" }
    }
    return keys
}

fun sinceMain() {
    val cache = File(".cache/since").apply { mkdirs() }
    val outDir = File("api/versions").apply { mkdirs() }
    val disposable = Disposer.newDisposable()
    val config = CompilerConfiguration()
    config.put(CommonConfigurationKeys.MODULE_NAME, "m3docs")
    config.put(org.jetbrains.kotlin.cli.FrontendConfigurationKeys.EXTENSIONS_STORAGE,
        org.jetbrains.kotlin.compiler.plugin.CompilerPluginRegistrar.ExtensionStorage())
    val env = KotlinCoreEnvironment.createForProduction(disposable, config, EnvironmentConfigFiles.JVM_CONFIG_FILES)
    for ((id, versions) in SINCE_VERSIONS) {
        val lib = LIBS.first { it.id == id }
        for (v in versions) {
            val out = File(outDir, "$id-$v.txt")
            if (out.exists()) continue
            val name = "${lib.artifact}-$v-sources.jar"
            val jar = File(cache, name)
            if (!jar.exists()) {
                val url = "${lib.repo}/${lib.group.replace('.', '/')}/${lib.artifact}/$v/$name"
                println("Downloading $url")
                java.net.URI(url).toURL().openStream().use { input -> jar.outputStream().use { input.copyTo(it) } }
            }
            val ex = Extractor(KtPsiFactory(env.project, markGenerated = false))
            ex.readLib(lib.copy(version = v), jar)
            val keys = keysOf(ex.decls)
            out.writeText(keys.joinToString("\n") + "\n")
            println("${id.padEnd(20)} $v: ${keys.size} names")
        }
    }
    Disposer.dispose(disposable)
}
