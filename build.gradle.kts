plugins {
    // This tells Gradle: "Use 2.3.20 whenever anyone asks for Kotlin"
    kotlin("jvm") version "2.3.20" apply false
    kotlin("plugin.spring") version "2.3.20" apply false
    kotlin("plugin.jpa") version "2.3.20" apply false

    id("org.springframework.boot") version "4.0.6" apply false
    id("io.spring.dependency-management") version "1.1.6"
}

allprojects {
    group = "com.exterro.supply"
    version = "1.0.0-SNAPSHOT"
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "io.spring.dependency-management")

    // Explicit Java configuration
    configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    dependencies {
        val bomBoot = "org.springframework.boot:spring-boot-dependencies:4.0.6"
        val bomAi = "org.springframework.ai:spring-ai-bom:2.0.0-M5"

        "implementation"(platform(bomBoot))
        "implementation"(platform(bomAi))

        // ADD THIS LINE
        "implementation"("org.jetbrains.kotlin:kotlin-reflect")

        "compileOnly"("org.projectlombok:lombok")
        "annotationProcessor"("org.projectlombok:lombok")
    }
}