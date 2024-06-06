plugins {
    kotlin("jvm") version "1.9.10"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.codeblessing.sourceamazing:sourceamazing-schema-api:3.0.2")
    implementation("org.codeblessing.sourceamazing:sourceamazing-builder-api:3.0.2")
    implementation("org.codeblessing.sourceamazing:sourceamazing-xml-schema-api:3.0.2")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-schema:3.0.2")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-builder:3.0.2")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-xml-schema:3.0.2")
}

application {
    mainClass.set("org.codeblessing.sourceamazing.example.HtmlFormEntryPointKt")
}
