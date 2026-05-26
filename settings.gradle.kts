pluginManagement {
    repositories {
        gradlePluginPortal() // This is where org.jetbrains.kotlin.jvm lives
        mavenCentral()
        maven { url = uri("https://repo.spring.io/milestone") }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        mavenCentral()
        maven { url = uri("https://repo.spring.io/milestone") }
    }
}

rootProject.name = "backend-parent"
include("shared-domain", "mcp-tool-server", "ai-orchestrator")