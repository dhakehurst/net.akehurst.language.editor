[![Maven Central](https://img.shields.io/maven-central/v/net.akehurst.language.editor/agl-editor-compose.svg)](https://central.sonatype.com/artifact/net.akehurst.language.editor/agl-editor-compose)
![Kotlin Version](https://img.shields.io/badge/dynamic/regex?url=https%3A%2F%2Fraw.githubusercontent.com%2Fdhakehurst%2Fnet.akehurst.language.editor%2Frefs%2Fheads%2Fmaster%2Fnet.akehurst.language.editor%2Fgradle%2Flibs.versions.toml&search=kotlin%20%3D%20%22(%5B%5E%22%5D%2B)%22&replace=%241&label=Kotlin&color=green&link=https%3A%2F%2Fkotlinlang.org%2F)

# AGL Editor(s): Editors with AGL integration
### net.akehurst.language.editor

Current editors
- Compose
- Ace - (legacy, may need fixing)
- Monaco (legacy, may need fixing)
- CK (legacy, may need fixing)

## Demo

The module `net.akehurst.language.editor/agl-editor-demo` is a Compose Multiplatform demo of the AGL Compose editor
(define a language with grammar, style, types, transform, references and format; edit sentences and see the parse tree and AST).
It targets JVM desktop and wasmJs (browser). From `net.akehurst.language.editor`:

- desktop: `./gradlew :agl-editor-demo:run`
- browser: `./gradlew :agl-editor-demo:wasmJsBrowserDevelopmentRun`

Many of the demo's examples are languages from the AGL `language-repository`. They are not copied into this repository:
the build copies them from a checkout of [net.akehurst.language](https://github.com/dhakehurst/net.akehurst.language)
at the tag of the AGL version used (`v<nal-agl>` from `gradle/libs.versions.toml`).
By default the checkout is a sibling of this repository (`../net.akehurst.language`); give another one with `-PaglRepoDir=<path>`.
The mapping from examples to repository files is in `agl-editor-demo/build.gradle.kts`.
