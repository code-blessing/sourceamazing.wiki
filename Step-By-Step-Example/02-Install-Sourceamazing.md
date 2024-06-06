Let us start and build step by step our little html form generator.
The example is also downloadable by cloning this wiki repository.

This tutorial assumes that you are familiar with [Gradle](https://gradle.org/) to run 
a kotlin application in Gradle using the [gradle _application_ plugin](https://docs.gradle.org/current/userguide/application_plugin.html).

## Structure of a new Gradle project

Define in your existing gradle build or in a new gradle build a new 
separate (sub-)project directory.

Finally, we will end up with the minimal structure of the following files.

```
.
├── src
│   └── main
│       └── kotlin
│            └── org
│                └── codeblessing
│                    └── sourceamazing
│                        └── example
│                            └── HtmlFormEntryPoint.kt (File)
├── WebContent
├── .gitignore (File)
└── build.gradle.kts (File)
```
About the files: 
* All kotlin files defined in the following sections will be but into the
_src/main/kotlin_ directory. In the example, all files are in the package
_org.codeblessing.sourceamazing.example_.
* The file _HtmlFormEntryPoint.kt_ is the entry point of the html form generation.
* The _.gitignore_ file should exclude the content of the directory _WebContent_ and _schema_.
* The _build.gradle.kts_ defines the gradle dependencies to SourceAmazing.


We will go through each of the files and describe its content.

### _build.gradle.kts_: Define the gradle subproject


Create a new project or subproject with this Gradle script _build.gradle.kts_:

```{data-filename="build.gradle.kts"}
plugins {
    kotlin("jvm") version "1.9.10"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.codeblessing.sourceamazing:sourceamazing-schema-api:3.0.1")
    implementation("org.codeblessing.sourceamazing:sourceamazing-builder-api:3.0.1")
    implementation("org.codeblessing.sourceamazing:sourceamazing-xml-schema-api:3.0.1")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-schema:3.0.1")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-builder:3.0.1")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-xml-schema:3.0.1")
}

application {
    mainClass.set("org.codeblessing.sourceamazing.example.HtmlFormEntryPointKt")
}


```
Some explanations:
* The `kotlin` plugin is to compile our .kt files.
* The `application` plugin let us run SourceAmazing using the command ```./gradlew run```.
* Using the ``mavenCentral`` is necessary to download the SourceAmazing dependencies.
* The main file ``org.codeblessing.sourceamazing.example.HtmlFormEntryPointKt`` let you
  run your kotlin code. This file needs a function called ``main``.

### _.gitignore_: Exclude generated files

As SourceAmazing will generate files in your repository, you should add a _.gitignore_ file:

```
schema
WebContent/*

```
We ignore all generated HTML files in the `WebContent` and the `schema` directory.

#### Run the code generator for the first time

Add the following code to the ``HtmlFormEntryPoint.kt`` file:

```kotlin
package org.codeblessing.sourceamazing.example

fun main() {
  println("Hello HTML Form Generator")
}
```

Then, run the SourceAmazing code generator using the gradle command line:
```shell
./gradlew run
```

You should see the text ``Hello HTML Form Generator`` printed to the console.

Congratulation, your code generator is running.

## Next steps

Now that we have the kotlin application running, we need to fill it with life.
 
