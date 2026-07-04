This tutorial assumes familiarity with [Gradle](https://gradle.org/) and the
[application plugin](https://docs.gradle.org/current/userguide/application_plugin.html).
The example is also downloadable by cloning this wiki repository.

## Project structure

Create a Gradle project with the following structure:

```
.
├── src
│   └── main
│       └── kotlin
│            └── org
│                └── codeblessing
│                    └── sourceamazing
│                        └── example
│                            └── PhonebookEntryPoint.kt (File)
├── output
├── .gitignore (File)
└── build.gradle.kts (File)
```

### build.gradle.kts

```{data-filename="build.gradle.kts"}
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


```

### .gitignore

```
output/*

```

### Verify the setup

Add the following code to `PhonebookEntryPoint.kt`:

```kotlin
package org.codeblessing.sourceamazing.example

fun main() {
  println("Hello Phonebook Generator")
}
```

Run it:
```shell
./gradlew run
```

You should see `Hello Phonebook Generator` printed to the console.

**Next step:** [Setup The Process](03-Setup-The-Process)
