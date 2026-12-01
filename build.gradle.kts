plugins {
    kotlin("jvm") version "2.5.0-RC2"
    id("com.sschr15.chekt") version "0.3.2"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("tools.aqua:z3-turnkey:4.12.2.1")

    // From https://github.com/sschr15/advent-of-code/tree/2024/z3
//    implementation(files("z3/kotlin-z3-wrapper.jar"))
}

kotlin {
    compilerOptions {
        optIn.addAll(listOf( // opting in works around KTIJ-22253 and makes code a slight bit cleaner
            "kotlin.time.ExperimentalTime",
            "kotlin.ExperimentalStdlibApi",
            "kotlin.contracts.ExperimentalContracts",
            "kotlin.experimental.ExperimentalTypeInference",
        ))

        freeCompilerArgs.addAll(
            "-Xcontext-sensitive-resolution", // enums can be referenced by names with a `when` enum condition, and similar
//            "-Xdirect-java-actualization", // for multiplatform, actual classes implemented in java
            "-Xwhen-expressions=indy", // compile `when` expressions on types into invokedynamic (java 21+)
            "-Xreturn-value-checker=full", // warn on unused return values
            "-Xname-based-destructuring=complete", // use new destructuring

            "-Xwarning-level=NOTHING_TO_INLINE:disabled",
        )
    }
}

tasks {
    sourceSets {
        main {
            java.srcDirs("src")
        }
    }

    wrapper {
        gradleVersion = "9.9.1"
    }
}