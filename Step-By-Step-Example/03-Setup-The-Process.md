We now need to set up the main process. For this, we create some empty kotlin interface 
and classes, which will be modified later on.

### _HtmlFormSchema.kt_: The schema were the available concepts will be listed

The file `HtmlFormSchema.kt` points to all concepts. Define this
interface in the same example root package `org.codeblessing.sourceamazing.example`:
```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.schema.api.Schema

@Schema(concepts = [
    // currently no concepts defined
])
interface HtmlFormSchema {
  // currently no query functions defined
}

```

### _HtmlFormBuilder.kt_: The root builder to define DSL and builder functions
In the Subpackage `dsl`, define another (currently empty) interface in the file
`HtmlFormBuilder.kt`:

```kotlin
package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.builder.api.annotations.*

@Builder
interface HtmlFormBuilder {
  // more is here to come
}
```

### _HtmlFormDataCollector.kt_: Gather data about the HTML forms to create

The file `HtmlFormDataCollector.kt` in the package `org.codeblessing.sourceamazing.example`
will be responsible to collect the data about our HTML forms like form title, sections, 
input fields and so on.
The data collection is done with help of the `HtmlFormBuilder`, so we pass the builder 
as method parameter into the class:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.dsl.HtmlFormBuilder

object HtmlFormDataCollector {
    
    fun collectHtmlFormInputData(dataCollector: HtmlFormBuilder) {
        // use the dataCollector to collect data
    }
}

```

### _HtmlFormGenerator.kt_: Create HTML templates from the schema classes

The file `HtmlFormGenerator.kt` in the package `org.codeblessing.sourceamazing.example`
will be responsible to write HTML templates to the file system and receives  
an instance of the HtmlFormSchema interface as method parameter:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.HtmlFormSchema

object HtmlFormGenerator {

    fun generateHtmlForms(schemaInstance: HtmlFormSchema) {
        println("Generate the HTML Forms")
        // here, we will generate the HTML templates and write the file to the file system
    }
}

```

## _HtmlFormEntryPoint.kt_: Set up the process for the code generation

As we have now all parts together, we can use SourceAmazing and wire all previously 
created classes and interfaces together.

In the already created `HtmlFormEntryPoint.kt` class, extend the main 
function with the following lines:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.builder.api.BuilderApi
import org.codeblessing.sourceamazing.example.dsl.HtmlFormBuilder
import org.codeblessing.sourceamazing.schema.api.SchemaApi

fun main() {

    // collect the input data using SourceAmazing and receive an instance of HtmlFormSchema
    // to query the collected data
    val htmlForms: HtmlFormSchema = SchemaApi.withSchema(HtmlFormSchema::class) { schemaContext ->
        BuilderApi.withBuilder(schemaContext, HtmlFormBuilder::class) { htmlFormBuilder ->
            HtmlFormDataCollector.collectHtmlFormInputData(htmlFormBuilder)
        }
    }

    // Use the collected data to generate the HTML templates
    HtmlFormGenerator.generateHtmlForms(htmlForms)
}

```

Some explanations about the process:

With `SchemaApi.withSchema(HtmlFormSchema::class)`, you call SourceAmazing to get a 
schema (a kotlin interface with some Annotations) and validate and register this schema.
The method provide you (as a lambda parameter `{ schemaContext -> }`) the information 
about this registered schema.

You then can use this schema (represented by `schemaContext`) and pass it to e.g. 
to a builder (or read data from an XML file, this is not shown in this tutorial).

With `BuilderApi.withBuilder(schemaContext, HtmlFormBuilder::class)`, you declare a 
builder interface and SourceAmazing creates dynamically an implementation for that 
interface and pass it back to you (as lambda parameter `{ htmlFormBuilder -> }`).
This provided `htmlFormBuilder` instance can then be used to add data to your 
schema model.

When all data is collected, the `SchemaApi.withSchema(HtmlFormSchema::class)` method
creates dynamically an implementation of the `HtmlFormSchema` interface and 
returns it.

This `htmlForms` instance can than be used to get the collected data and generated 
the HTML templates, which is done in the `HtmlFormGenerator`.

### Run the code generator 

Run the SourceAmazing code generator using the gradle command line:
```shell
./gradlew run
```

As a result, the text "Generate the HTML Forms" should be printed out.

Congratulation, your code generator process is running.

## Next steps

It is time to define the _concepts_ and _facets_ of our HTML form code 
generator.
 
