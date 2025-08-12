rootProject.name = "Conspectus"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
        // Node.js distribution repository for Kotlin/JS
        ivy {
            name = "Node dist"
            url = uri("https://nodejs.org/dist/")
            patternLayout {
                artifact("[artifact]-[revision].[ext]")
            }
            content {
                includeGroup("org.nodejs")
            }
            metadataSources {
                artifact()
            }
        }
    }
}

include(":composeApp")
include(":server")
include(":shared")