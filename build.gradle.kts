import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.dokka)
    alias(libs.plugins.detekt)
    alias(libs.plugins.ktlint.gradle)
    id("convention.publication")
}

repositories {
    maven {
        name = "aliyun"
        setUrl("https://packages.aliyun.com/66b7f208953179b1ec5f5db8/maven/2486646-snapshot-3qr5na")
        credentials {
            username = "66b7e3a18043c5959c0c01e2"
            password = "no2udBiPX]2("
        }
    }
    maven("https://maven.aliyun.com/repository/public")
    maven("https://maven.aliyun.com/repository/central")
    maven("https://maven.aliyun.com/repository/google")
    maven("https://mirrors.tencent.com/nexus/repository/maven-tencent/")
    maven("https://mirrors.tencent.com/nexus/repository/gradle-plugins/")
    google()
    mavenCentral()
}

group = "io.github.koalaplot"
version = "0.12.0-dev1-kuikly-2.0.21-SNAPSHOT"

kotlin {
    explicitApi()

    androidTarget {
        publishLibraryVariants("release")
        compilations.configureEach {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_11)
                }
            }
        }
    }

    iosArm64()
    iosSimulatorArm64()
    ohosArm64()

    js(IR) {
        browser()
    }

    jvm("desktop") {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    @OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            api(libs.compose.ui)
            api(libs.compose.animation)
            implementation(libs.kotlinx.coroutines)
        }

        commonTest.dependencies {
            implementation(kotlin("test"))
        }

        named("desktopMain") {
            dependsOn(commonMain.get())
            dependencies {}
        }

        named("desktopTest") {
            dependencies {
                implementation(kotlin("test"))
            }
        }

        val iosArm64Main by getting
        val iosSimulatorArm64Main by getting
        iosMain {
            dependsOn(commonMain.get())
            dependencies { }
            iosArm64Main.dependsOn(this)
            iosSimulatorArm64Main.dependsOn(this)
        }
        val ohosArm64Main by getting {
            dependsOn(commonMain.get())
        }
    }

    @OptIn(ExperimentalKotlinGradlePluginApi::class)
    compilerOptions {
        freeCompilerArgs.add("-opt-in=kotlin.RequiresOptIn")
    }
}

android {
    namespace = "io.github.koalaplot"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    publishing {
        singleVariant("release")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dokka {
    moduleName.set("Koala Plot Core")

    dokkaPublications.html {
        outputDirectory.set(layout.buildDirectory.dir("docs/api/${project.version}"))
    }

    pluginsConfiguration.html {
        customStyleSheets.from("src/docs/dokka/logo-styles.css")
        customAssets.from("src/docs/assets/images/logo-icon.svg")
    }
}

detekt {
    source.setFrom("src/androidMain", "src/commonMain", "src/desktopMain", "src/iosMain", "src/jsMain", "src/wasmJsMain")
    parallel = true
    config.setFrom("$rootDir/detekt.yml")
    buildUponDefaultConfig = true
}

ktlint {
    version.set("1.8.0")
}

dependencies {
    ktlintRuleset(libs.ktlint.compose)
}
