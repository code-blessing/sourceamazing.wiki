We now need to set up the main process. For this, we create some empty kotlin
classes, which will be modified later on.

### _PhonebookDataCollector.kt_: Gather data about the phonebook

The file `PhonebookDataCollector.kt` in the package `org.codeblessing.sourceamazing.example`
will be responsible to collect the data about our employee phonebook like employee names,
phone types, phone numbers and so on.
The data collection is done with help of a builder DSL, so we pass the builder
as method parameter into the class:

```kotlin
package org.codeblessing.sourceamazing.example

object PhonebookDataCollector {

    fun collectPhonebookData(dataCollector: Any) {
        // use the dataCollector to collect data
    }
}

```

### _PhonebookGenerator.kt_: Create output from the collected data

The file `PhonebookGenerator.kt` in the package `org.codeblessing.sourceamazing.example`
will be responsible to write the phonebook output to the file system and receives
an instance of the `EmployeePhonebook` class as method parameter:

```kotlin
package org.codeblessing.sourceamazing.example

object PhonebookGenerator {

    fun generatePhonebook(phonebook: Any) {
        println("Generate the Phonebook")
        // here, we will generate the phonebook output and write the file to the file system
    }
}

```

## _PhonebookEntryPoint.kt_: Set up the process for the code generation

As we have now all parts together, we can use SourceAmazing and wire all previously
created classes together.

In the already created `PhonebookEntryPoint.kt` class, extend the main
function with the following lines:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.schema.api.SchemaApi

fun main() {

    // collect the input data using SourceAmazing and receive an instance of EmployeePhonebook
    // to query the collected data
    val phonebook: EmployeePhonebook = SchemaApi.withSchema(EmployeePhonebook::class) { schemaContext ->
        // we will add the builder and data collection here later
    }

    // Use the collected data to generate the phonebook output
    PhonebookGenerator.generatePhonebook(phonebook)
}

```

Some explanations about the process:

With `SchemaApi.withSchema(EmployeePhonebook::class)`, you call SourceAmazing to analyze
a root class (a Kotlin data class or interface) and all its referenced classes.
SourceAmazing uses Kotlin reflection to understand the structure of your data model.
The method provides you (as a lambda parameter `{ schemaContext -> }`) a schema context
to collect data.

When all data is collected, the `SchemaApi.withSchema(EmployeePhonebook::class)` method
creates dynamically an instance of `EmployeePhonebook` populated with the collected data
and returns it.

This `phonebook` instance can then be used to get the collected data and generate
the phonebook output, which is done in the `PhonebookGenerator`.

### Run the code generator

Run the SourceAmazing code generator using the gradle command line:
```shell
./gradlew run
```

As a result, the text "Generate the Phonebook" should be printed out.

Congratulation, your code generator process is running.

## Next steps

It is time to define the data model classes for our phonebook.

**Next step:** [Defining The Schema](04-Defining-The-Schema)

