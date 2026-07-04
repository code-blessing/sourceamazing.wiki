plugins {
    kotlin("jvm") version "1.9.24"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.codeblessing.sourceamazing:sourceamazing-schema-api:4.0.0")
    implementation("org.codeblessing.sourceamazing:sourceamazing-builder-api:4.0.0")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-schema:4.0.0")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-builder:4.0.0")

    implementation("org.jetbrains.kotlin:kotlin-reflect")
}

application {
    mainClass.set("org.codeblessing.sourceamazing.example.PhonebookEntryPointKt")
}
