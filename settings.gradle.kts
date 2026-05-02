pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
//    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        /*สำหรับเรียก dependency
        * build aar แล้วไปเพิ่ม dependency
        * debugImplementation("com.example.test_module:flutter_debug:1.0")
            releaseImplementation("com.example.test_module:flutter_release:1.0")
             add("profileImplementation", "com.example.test_module:flutter_profile:1.0")
        * */
        maven("https://storage.googleapis.com/download.flutter.io")
        maven(url = "test_module/build/host/outputs/repo")

    }
}

rootProject.name = "HybridApp"
include(":app")

includeBuild("test_module/.android")