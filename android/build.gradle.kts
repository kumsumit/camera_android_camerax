import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.tasks.testing.Test
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    kotlin("android")
}

group = "io.flutter.plugins.camerax"
version = "1.0"

repositories {
    google()
    mavenCentral()
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_21)
    }
}

extensions.configure<LibraryExtension>("android") {

    namespace = "io.flutter.plugins.camerax"

    compileSdk = 37

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner =
            "androidx.test.runner.AndroidJUnitRunner"
    }

    testOptions {
        unitTests {
            isIncludeAndroidResources = true
            isReturnDefaultValues = true
        }
    }

    lint {
        checkAllWarnings = true
        warningsAsErrors = true

        disable += setOf(
            "AndroidGradlePluginVersion",
            "GradleDependency",
            "InvalidPackage",
            "NewerVersionAvailable"
        )

        baseline = file("lint-baseline.xml")
    }
}

/**
 * Configure all JVM test tasks
 */
tasks.withType<Test>().configureEach {

    outputs.upToDateWhen { false }

    testLogging {
        events(
            org.gradle.api.tasks.testing.logging.TestLogEvent.PASSED,
            org.gradle.api.tasks.testing.logging.TestLogEvent.SKIPPED,
            org.gradle.api.tasks.testing.logging.TestLogEvent.FAILED,
            org.gradle.api.tasks.testing.logging.TestLogEvent.STANDARD_OUT,
            org.gradle.api.tasks.testing.logging.TestLogEvent.STANDARD_ERROR
        )

        showStandardStreams = true
    }

    jvmArgs("-Xmx1G")
}

dependencies {

    val cameraxVersion = "1.6.1"

    implementation("androidx.camera:camera-core:$cameraxVersion")
    implementation("androidx.camera:camera-camera2:$cameraxVersion")
    implementation("androidx.camera:camera-lifecycle:$cameraxVersion")
    implementation("androidx.camera:camera-video:$cameraxVersion")

    implementation("com.google.guava:guava:33.5.0-android")

    testImplementation("junit:junit:4.13.2")

    testImplementation("org.mockito:mockito-core:5.23.0")
    testImplementation("org.mockito:mockito-inline:5.2.0")

    testImplementation("androidx.test:core:1.7.0")

    testImplementation("org.robolectric:robolectric:4.16")
}