plugins {
    kotlin("jvm")
    application
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-compiler-embeddable:2.4.21")
}


kotlin {
    compilerOptions {
        // We only use the compiler's parser (PSI); these APIs are marked unstable.
        optIn.addAll(
            "org.jetbrains.kotlin.config.CompilerConfiguration.Internals",
            "org.jetbrains.kotlin.CoreEnvironmentDeprecation",
            "org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi",
        )
    }
}

application {
    mainClass.set("m3docs.ExtractKt")
}

tasks.named<JavaExec>("run") {
    // Paths are relative to the docs root (one level up).
    workingDir = rootProject.projectDir.parentFile
    // ./gradlew :extractor:run -Psince writes api/versions/ for the "Since" labels instead.
    args = if (project.hasProperty("since")) listOf("--since") else listOf("api/material3.json")
}
