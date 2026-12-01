plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm") version "2.2.0"
    // IntelliJ Platform Gradle Plugin 2.x (replaces the deprecated org.jetbrains.intellij 1.x)
    id("org.jetbrains.intellij.platform") version "2.20.1"
}

group = "com.github.dprai"
version = providers.gradleProperty("pluginVersion").get()

repositories {
    mavenCentral()
    intellijPlatform {
        defaultRepositories()
    }
}

dependencies {
    intellijPlatform {
        // Target Rider; version comes from gradle.properties (platformVersion)
        rider(providers.gradleProperty("platformVersion").get())

        pluginVerifier()
        zipSigner()
    }
}

kotlin {
    // Rider 2026.1 (branch 261) runs on JDK 21
    jvmToolchain(21)
}

intellijPlatform {
    pluginConfiguration {
        ideaVersion {
            // 261 = Rider 2026.1; allow install up to the current newest line (263 = 2026.3)
            sinceBuild = "261"
            untilBuild = "263.*"
        }
    }

    signing {
        certificateChain = providers.environmentVariable("CERTIFICATE_CHAIN")
        privateKey = providers.environmentVariable("PRIVATE_KEY")
        password = providers.environmentVariable("PRIVATE_KEY_PASSWORD")
    }

    publishing {
        token = providers.environmentVariable("PUBLISH_TOKEN")
    }

    pluginVerification {
        ides {
            recommended()
        }
    }
}
