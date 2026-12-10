plugins {
    `kotlin-dsl`
}

gradlePlugin {
    plugins {
        register("telegramBuildPlugin") {
            id = "org.telegram.build-plugin"
            implementationClass = "org.telegram.plugin.TelegramBuildPlugin"
        }
        register("telegramBuildAppPlugin") {
            id = "org.telegram.build-app-plugin"
            implementationClass = "org.telegram.plugin.TelegramBuildAppPlugin"
        }
    }
}

repositories {
    // buildSrc is an independent Gradle build; keep its repositories resilient too.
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

dependencies {
    implementation(gradleApi())
    implementation("com.android.tools.build:gradle:9.1.1")
    implementation("com.android.tools:sdk-common:32.1.1")
    implementation("com.google.code.gson:gson:2.15.0")
}
