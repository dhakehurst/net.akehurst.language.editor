/**
 * Copyright (C) 2026 Dr. David H. Akehurst (http://dr.david.h.akehurst.net)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// Demo application for the AGL Compose editor: JVM desktop and wasmJs (browser)

plugins {
    id("project-conventions")
    alias(libs.plugins.compose)
    alias(libs.plugins.kotlin.compose)
}

// do not publish
tasks.withType<AbstractPublishToMaven> { onlyIf { false } }

repositories {
    google()
}

kotlin {
    jvm {
        mainRun {
            mainClass = "net.akehurst.language.editor.demo.MainJvmKt"
        }
    }
    wasmJs {
        outputModuleName = "agl-editor-demo"
        browser {
            commonWebpackConfig {
                outputFileName = "agl-editor-demo.js"
            }
        }
        binaries.executable()
    }

    sourceSets {
        commonMain {
            dependencies {
                implementation(project(":agl-editor-compose"))
                implementation(project(":agl-language-service"))
                implementation(libs.nak.compose.code.editor)
                implementation(libs.nak.compose.components)
                implementation(libs.nak.compose.layout.multipane)
                implementation(libs.bundles.compose)
                implementation(libs.compose.navigation)
                implementation(libs.kotlinx.coroutines)
                implementation(libs.nak.kotlinx.logging.common)
            }
        }
        jvmMain {
            dependencies {
                implementation(compose.desktop.currentOs)
            }
        }
    }
}

// ---- example files ----
// Many examples are languages from the AGL language-repository (net.akehurst.language/language-repository/languages).
// They are not duplicated here: they are copied at build time from a checkout of net.akehurst.language
// at the tag of the AGL version used (v<nal-agl>). The checkout is given by the property 'aglRepoDir',
// default: a sibling checkout '../../net.akehurst.language' of this repository.
// Files in src/commonMain/composeResources hold the demo-only parts (sentence.txt, info.txt, files the repo does not have).
val aglRepoDir: File = (findProperty("aglRepoDir") as String?)?.let { rootProject.file(it) }
    ?: rootProject.projectDir.resolve("../../net.akehurst.language")
val languageRepositoryDir = aglRepoDir.resolve("net.akehurst.language/language-repository/languages")

// example id -> (directory in language-repository, map of example file name -> file name in the repository)
val examplesFromLanguageRepository = mapOf(
    "ANSI_C" to ("ansiC/version_11" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "style.agl-sty" to "style.agl-sty")),
    "GraphvizDot" to ("dot/version_9.0.0" to mapOf("grammar.agl-grm" to "grammar.agl-grm")),
    // TODO dhakehurst/net.akehurst.language#72: on the next agl release use Java/version_8/languages/aglModular
    "Java8" to ("Java/version_8/languages/aglSpec" to mapOf("grammar.agl-grm" to "grammar.agl-grm")),
    "KerML_2_Agl" to ("KerML/v1.1_2026-09/languages/agl" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "references.agl-ref" to "references.agl-ref", "style.agl-sty" to "style.agl-sty")),
    "KerML_2_Std" to ("KerML/v1.1_2026-09/languages/standard" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "style.agl-sty" to "style.agl-sty")),
    "MScript" to ("MScript/version_" to mapOf("grammar.agl-grm" to "grammar.agl-grm")),
    "SQL" to ("sql/version_" to mapOf(
        "grammar.agl-grm" to "grammar.agl-grm", "style.agl-sty" to "style.agl-sty", "format.agl-fmt" to "format.agl-fmt",
        "references.agl-ref" to "reference.agl-ref", "sentence.txt" to "sentence.txt", "info.txt" to "info.txt"
    )),
    "Statecharts" to ("Statecharts/version_" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "references.agl-ref" to "references.agl-ref", "types.agl-typ" to "typemodel.agl-typ")),
    "SysML_2_Agl" to ("SysML/v2.1_2026-09/languages/agl" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "references.agl-ref" to "references.agl-ref", "style.agl-sty" to "style.agl-sty")),
    "SysML_2_Std" to ("SysML/v2.1_2026-09/languages/standard" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "style.agl-sty" to "style.agl-sty")),
    "TraceabilityQuery" to ("vistraq/version_" to mapOf("grammar.agl-grm" to "grammar.agl-grm", "references.agl-ref" to "references.agl-ref")),
    // TODO dhakehurst/net.akehurst.language#72: on the next agl release copy Xml too
    // Xml: not yet copied, the grammar in v4.2.4.0 lacks '#skipRequiredBetweenTokens: false' (fixed in agl 4.2.4.10-inwork);
    // add "Xml" to ("xml/version_" to mapOf("grammar.agl-grm" to "grammar.agl-grm")) and delete the demo copy when nal-agl moves past 4.2.4.0
)

val demoResources = tasks.register<Sync>("demoResources") {
    description = "composeResources of the demo plus the example files copied from the AGL language-repository"
    inputs.property("examplesFromLanguageRepository", examplesFromLanguageRepository.toString())
    into(layout.buildDirectory.dir("generated/demoResources"))
    // a file must come from exactly one place
    duplicatesStrategy = DuplicatesStrategy.FAIL
    from("src/commonMain/composeResources")
    for ((eg, src) in examplesFromLanguageRepository) {
        val (dir, files) = src
        for ((target, source) in files) {
            from(languageRepositoryDir.resolve("$dir/$source")) {
                into("files/examples/$eg")
                rename { target }
            }
        }
    }
    doFirst {
        val missing = examplesFromLanguageRepository.flatMap { (_, src) -> src.second.values.map { languageRepositoryDir.resolve("${src.first}/$it") } }.filterNot { it.exists() }
        check(missing.isEmpty()) { "AGL language-repository files not found (set -PaglRepoDir=<checkout of net.akehurst.language>):\n  ${missing.joinToString("\n  ")}" }
    }
}

compose.resources {
    packageOfResClass = "net.akehurst.language.editor.demo.resources"
    customDirectory(sourceSetName = "commonMain", directoryProvider = demoResources.map { layout.buildDirectory.dir("generated/demoResources").get() })
}

compose.desktop {
    application {
        mainClass = "net.akehurst.language.editor.demo.MainJvmKt"
        nativeDistributions {
            packageName = "agl-editor-demo"
        }
    }
}

// test_examples reads the generated example files
tasks.named("jvmTest") { dependsOn(demoResources) }
