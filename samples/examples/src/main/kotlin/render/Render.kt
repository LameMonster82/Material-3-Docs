package render

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Typography
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.use
import org.jetbrains.skia.EncodedImageFormat
import java.io.File

enum class Theme { BASELINE, EXPRESSIVE }

class Example(val id: String, val theme: Theme, val content: @Composable () -> Unit)

/** Pixel density of the screenshots. 2x keeps them sharp on HiDPI screens; the site shows them at 1x size. */
private val DENSITY = Density(2f)

/** Inter (from Google Fonts) for all pictures, so medium and bold weights render. The desktop default font lacks them. */
private val Inter = androidx.compose.ui.text.font.FontFamily(
    listOf(400 to androidx.compose.ui.text.font.FontWeight.Normal, 500 to androidx.compose.ui.text.font.FontWeight.Medium,
        600 to androidx.compose.ui.text.font.FontWeight.SemiBold, 700 to androidx.compose.ui.text.font.FontWeight.Bold)
        .map { (w, weight) -> androidx.compose.ui.text.platform.Font("fonts/Inter-$w.ttf", weight) }
)

private fun Typography.withFont(font: androidx.compose.ui.text.font.FontFamily): Typography {
    fun androidx.compose.ui.text.TextStyle.f() = copy(fontFamily = font)
    return Typography(
        displayLarge = displayLarge.f(), displayMedium = displayMedium.f(), displaySmall = displaySmall.f(), headlineLarge = headlineLarge.f(), headlineMedium = headlineMedium.f(), headlineSmall = headlineSmall.f(),
        titleLarge = titleLarge.f(), titleMedium = titleMedium.f(), titleSmall = titleSmall.f(), bodyLarge = bodyLarge.f(), bodyMedium = bodyMedium.f(), bodySmall = bodySmall.f(),
        labelLarge = labelLarge.f(), labelMedium = labelMedium.f(), labelSmall = labelSmall.f(),
        displayLargeEmphasized = displayLargeEmphasized.f(), displayMediumEmphasized = displayMediumEmphasized.f(), displaySmallEmphasized = displaySmallEmphasized.f(),
        headlineLargeEmphasized = headlineLargeEmphasized.f(), headlineMediumEmphasized = headlineMediumEmphasized.f(), headlineSmallEmphasized = headlineSmallEmphasized.f(),
        titleLargeEmphasized = titleLargeEmphasized.f(), titleMediumEmphasized = titleMediumEmphasized.f(), titleSmallEmphasized = titleSmallEmphasized.f(),
        bodyLargeEmphasized = bodyLargeEmphasized.f(), bodyMediumEmphasized = bodyMediumEmphasized.f(), bodySmallEmphasized = bodySmallEmphasized.f(),
        labelLargeEmphasized = labelLargeEmphasized.f(), labelMediumEmphasized = labelMediumEmphasized.f(), labelSmallEmphasized = labelSmallEmphasized.f(),
    )
}

private val InterTypography = Typography().withFont(Inter)

@Composable
private fun Themed(theme: Theme, dark: Boolean, content: @Composable () -> Unit) {
    val colors = if (dark) darkColorScheme() else lightColorScheme()
    val body: @Composable () -> Unit = {
        // Surface paints the page background colour, so pictures blend into the docs page.
        Surface(color = MaterialTheme.colorScheme.surface) { content() }
    }
    // Like a window or an Activity in an app: an owner for viewModel(), so ViewModel examples work.
    val viewModelOwner = androidx.compose.runtime.remember {
        object : androidx.lifecycle.ViewModelStoreOwner {
            override val viewModelStore = androidx.lifecycle.ViewModelStore()
        }
    }
    androidx.compose.runtime.CompositionLocalProvider(
        androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner provides viewModelOwner,
    ) {
        when (theme) {
            Theme.BASELINE -> MaterialTheme(colorScheme = colors, typography = InterTypography, content = body)
            Theme.EXPRESSIVE -> MaterialExpressiveTheme(colorScheme = colors, motionScheme = MotionScheme.expressive(), typography = InterTypography, content = body)
        }
    }
}

private fun renderPng(ex: Example, dark: Boolean): ByteArray {
    // Pass 1: measure how big the example wants to be.
    var size = IntSize.Zero
    ImageComposeScene(2400, 1600, DENSITY) {
        Box(Modifier.wrapContentSize(Alignment.TopStart).onSizeChanged { size = it }) {
            Themed(ex.theme, dark) { Box(Modifier.padding(16.dp)) { ex.content() } }
        }
    }.use { settle(it) }
    require(size.width > 0 && size.height > 0) { "Example ${ex.id} has no size" }

    // Pass 2: render at exactly that size. The second frame lets animations settle.
    return ImageComposeScene(size.width, size.height, DENSITY) {
        Themed(ex.theme, dark) { Box(Modifier.padding(16.dp)) { ex.content() } }
    }.use { scene ->
        val img = settle(scene)
        img.encodeToData(EncodedImageFormat.PNG)!!.bytes
    }
}

fun main(args: Array<String>) {
    val outDir = File(args.getOrElse(0) { "img" }).apply { mkdirs() }
    val filter = args.getOrNull(1)
    val todo = EXAMPLES.filter { filter == null || it.id.startsWith(filter) }
    var failed = 0
    // Render on the Swing thread, the "main thread" of a desktop app. Lifecycle code
    // (Navigation 3, ViewModel) refuses to run anywhere else.
    javax.swing.SwingUtilities.invokeAndWait {
        for (ex in todo) {
            try {
                for (dark in listOf(false, true)) {
                    File(outDir, "${ex.id}-${if (dark) "dark" else "light"}.png").writeBytes(renderPng(ex, dark))
                }
                println("ok   ${ex.id}")
            } catch (e: Throwable) {
                failed++
                println("FAIL ${ex.id}: ${e.message}")
            }
        }
    }
    println("Rendered ${todo.size - failed}/${todo.size} examples to ${outDir.absolutePath}")
    if (failed > 0) kotlin.system.exitProcess(1)
}

/** Steps through 2 seconds of frames so enter animations (sheets, menus) finish. Returns the last frame. */
private fun settle(scene: ImageComposeScene): org.jetbrains.skia.Image {
    var t = 0L
    var img = scene.render(t)
    while (t < 2_000_000_000L) {
        t += 50_000_000L
        img.close()
        img = scene.render(t)
    }
    return img
}
