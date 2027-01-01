import org.jetbrains.kotlin.gradle.ExperimentalJsTestDsl

plugins {
    kotlin("multiplatform")
}

// Wrapper version = {upstream npm version}-kt.{revision}. See the versioning section in AGENTS.md.
@Suppress("UNCHECKED_CAST")
val npmVersions = rootProject.extra["npmVersions"] as Map<String, String>
@Suppress("UNCHECKED_CAST")
val wrapperRevisions = rootProject.extra["wrapperRevisions"] as Map<String, Int>
val upstreamVersion = npmVersions.getValue("@logicflow/extension")
val wrapperRevision = wrapperRevisions.getValue(project.name)
// Empty in a release build, `-SNAPSHOT` in a working tree: see the note in the root build script.
@Suppress("UNCHECKED_CAST")
val versionSuffix = rootProject.extra["versionSuffix"] as String
version = "$upstreamVersion-kt.$wrapperRevision$versionSuffix"
description = "Kotlin/JS wrapper for the @logicflow/extension package."

kotlin {
    js {
        useEsModules()

        compilerOptions {
            target = "es2020"
        }

        browser {
            @OptIn(ExperimentalJsTestDsl::class)
            test {
                chromium()
            }
        }

        binaries.library()
    }

    compilerOptions {
        // Keep the public API in the klib; see the DCE note in AGENTS.md.
        freeCompilerArgs.add("-Xir-dce=false")
    }

    sourceSets {
        jsMain.dependencies {
            npm("@logicflow/extension", upstreamVersion)

            // Extension props and plugin methods carry LogicFlow types.
            api(project(":ktjs-logic-flow"))
            api(libs.kotlin.browser)
            api(libs.kotlin.js)
        }
        jsMain {
            languageSettings.optIn("kotlin.js.ExperimentalWasmJsInterop")
        }
        jsTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}
