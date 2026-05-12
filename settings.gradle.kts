rootProject.name = "ConceptLibrary"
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
    repositories {
        google {
            mavenContent {
                includeGroupAndSubgroups("androidx")
                includeGroupAndSubgroups("com.android")
                includeGroupAndSubgroups("com.google")
            }
        }
        mavenCentral()
    }
}

include(":composeApp")
include(":shared")
include(":shared:kotlin_basic")
include(":shared:kotlin_advanced")
include(":shared:coroutines")
include(":shared:flows")
include(":shared:actual_expect")
include(":shared:di")
include(":shared:mma")
include(":shared:compose")
include(":shared:mvi_vs_mvvm")