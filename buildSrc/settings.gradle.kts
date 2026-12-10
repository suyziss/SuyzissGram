pluginManagement {
    repositories {
        // buildSrc is a separate Gradle build and does not inherit root settings.
        maven {
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        maven {
            url = uri("https://repo.huaweicloud.com/repository/maven/")
        }
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositories {
        maven {
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        maven {
            url = uri("https://repo.huaweicloud.com/repository/maven/")
        }
        google()
        gradlePluginPortal()
        mavenCentral()
    }
}
