# Installation

Let us start and build step by step our little html form generator.
The example is also downloadable by cloning this wiki repository.

This tutorial assumes that you are familiar with [Gradle](https://gradle.org/) to run 
a kotlin application in gradle using the [gradle _application_ plugin](https://docs.gradle.org/current/userguide/application_plugin.html).

## Structure of a new Gradle project

Define in your existing gradle build or in a new gradle build a new 
separate (sub-)project directory.

Finally, we will end up with the minimal structure of the following files.

```
.
├── src
│   └── main
│       ├── kotlin
│       │    └── org
│       │        └── codeblessing
│       │            └── sourceamazing
│       │                └── example
│       │                    │── HtmlFormDomainSchema.kt (File)
│       │                    │── HtmlFormDomainUnit.kt (File)
│       │                    └── HtmlFormInputSchema.kt (File)
│       └── resources
│           └── META-INF
│               └── services
│                   └── org.codeblessing.sourceamazing.api.process.DomainUnit (File)
├── WebContent
├── .gitignore (File)
└── build.gradle.kts (File)
```
About the files: 
* The file _org.codeblessing.sourceamazing.api.process.DomainUnit_ will connect
the code generation of your project with the SourceAmazing framework.
* All kotlin files defined in the following sections will be but into the
_src/main/kotlin_ directory. In the example, all files are in the package
_org.codeblessing.sourceamazing.example_.
* The file _HtmlFormDomainUnit.kt_ is the entry point of the source generation.
* The _.gitignore_ file should exclude the content of the directory _WebContent_.
* The _build.gradle.kts_ defines the gradle dependencies to SourceAmazing.


We will go through each of the files and describe its content.

### _build.gradle.kts_: Define the gradle subproject


Create a new project or subproject with this Gradle script _build.gradle.kts_:

```{data-filename="build.gradle.kts"}
plugins {
    kotlin("jvm") version "1.9.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.codeblessing.sourceamazing:sourceamazing-api:2.0.0")
    runtimeOnly("org.codeblessing.sourceamazing:sourceamazing-engine:2.0.0")
}

application {
    mainClass.set("org.codeblessing.sourceamazing.engine.SourceamazingApplicationKt")
}

```
Some explanations:
* The `kotlin` plugin is to compile our .kt files.
* The `application` plugin let us run SourceAmazing using the command ```./gradlew run```.
* Using the ``mavenCentral`` is necessary to download the SourceAmazing dependencies.
* The main class let you run the SourceAmazing engine. This engine will search for all
  implementations of the ```org.codeblessing.sourceamazing.api.process.DomainUnit```
  using the _java service provider_ mechanism.

#### Run the code generator for the first time

Run the SourceAmazing code generator using the gradle command line:
```
./gradlew run
```

As you have not configured your project, nothing will be printed out, but SourceAmazing 
should already have been called and the gradle run command should have finished successfully.

### _HtmlFormDomainUnit.kt_: The entry point for the code generation

To have the code generation engine been kicked on with your configuration, we need to define 
an entry point for the source code generation engine.

Create a Domain Unit Class like this one:

```
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.api.parameter.ParameterAccess
import org.codeblessing.sourceamazing.api.process.DomainUnit
import org.codeblessing.sourceamazing.api.process.datacollection.extensions.DataCollectionExtensionAccess
import org.codeblessing.sourceamazing.api.process.templating.TargetFilesCollector
import org.codeblessing.sourceamazing.example.dsl.HtmlFormInputSchema
import org.codeblessing.sourceamazing.example.templates.HtmlPageTemplate

import java.nio.file.Path
import java.nio.file.Paths

class HtmlFormDomainUnit: DomainUnit<HtmlFormDomainSchema, HtmlFormInputSchema>(
    schemaDefinitionClass = HtmlFormDomainSchema::class,
    inputDefinitionClass = HtmlFormInputSchema::class,
) {

    companion object {
        val outputDirectory: Path = Paths.get("WebContent")
    }

    override fun collectInputData(parameterAccess: ParameterAccess, extensionAccess: DataCollectionExtensionAccess, dataCollector: HtmlFormInputSchema) {
        println("Successfully started HtmlFormDomainUnit!")
        // do nothing for the moment, but later fill in here the generation stuff...
    }

    override fun collectTargetFiles(parameterAccess: ParameterAccess, schemaInstance: HtmlFormDomainSchema, targetFilesCollector: TargetFilesCollector) {
        // do nothing for the moment, but later fill in here the generation stuff...
    }
}


```

The file is referencing an interface `HtmlFormDomainSchema.kt`. Define this 
interface in the same package:
```
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.api.process.schema.annotations.Schema

@Schema(concepts = [])
interface HtmlFormDomainSchema {
  // currently empty
}

```

In the Subpackage `dsl`, define another (currently empty) interface in the file 
`HtmlFormInputSchema.kt`:

```
package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.api.process.datacollection.builder.annotations.*

@Builder
interface HtmlFormInputSchema {
  // more is here to come
}
```


### Declare _HtmlFormDomainUnit.kt_ as a service provider

Create a new text file in the directory _META-INF/service_.
This text file is must be named _org.codeblessing.sourceamazing.api.process.DomainUnit_.
(The filename must be a fully qualified name of a java/kotlin interface and the file
content is a list of concrete implementations of this interface (a so called 
_java service provider_).

The content of this file in our example is simply:
```
org.codeblessing.sourceamazing.example.HtmlFormDomainUnit
```

What is a java service provider? 
> A Service Provider is configured and identified through a provider configuration file which is put in the resource directory META-INF/services. The file name is the fully-qualified name of the SPI (Service Provider Interface) and its content is the fully-qualified name of the SPI implementation.
>
><cite>from [www.baeldung.com/java-spi](https://www.baeldung.com/java-spi#2-service-provider-interface)</cite>


### _.gitignore_: Exclude generated files

As SourceAmazing will generate files in your repository, you should add a _.gitignore_ file:

```
WebContent/*

```
We ignore all generated HTML files in the `WebContent` directory.

### Run the code generator time

Run the SourceAmazing code generator using the gradle command line:
```
./gradlew run
```

As a result, the text "Successfully started HtmlFormDomainUnit!" should 
be printed out.

Congratulation, your code generator is running.

### Next steps

It is time to define the _concepts_ and _facets_ of our HTML form code 
generator.
 
