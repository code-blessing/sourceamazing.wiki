We now set up the main process by creating skeleton classes that will
be filled in later.

### PhonebookDataCollector.kt

Collects phonebook data (employee names, phone numbers, etc.) using
a builder DSL:

```kotlin
package org.codeblessing.sourceamazing.example

object PhonebookDataCollector {

    fun collectPhonebookData(dataCollector: Any) {
        // TODO use the dataCollector to collect data
    }
}

```

### PhonebookGenerator.kt

Writes the phonebook output to the file system:

```kotlin
package org.codeblessing.sourceamazing.example

object PhonebookGenerator {

    fun generatePhonebook(phonebook: Any) {
        println("Generate the Phonebook")
        // TODO here, we will generate the phonebook output and write the file to the file system
    }
}

```

## PhonebookEntryPoint.kt

Wire everything together using `SchemaApi.withSchema`:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.schema.api.SchemaApi

fun main() {

    // collect the input data using SourceAmazing and receive an instance of EmployeePhonebook
    // to query the collected data
    val phonebook: EmployeePhonebook = SchemaApi.withSchema(EmployeePhonebook::class) { schemaContext ->
        // TODO we will add the builder and data collection here later
    }

    // Use the collected data to generate the phonebook output
    PhonebookGenerator.generatePhonebook(phonebook)
}

```

`SchemaApi.withSchema(EmployeePhonebook::class)` analyzes the root class
and all its referenced classes via Kotlin reflection. It provides a
`schemaContext` for data collection, then creates and returns a populated
`EmployeePhonebook` instance.

### Verify

Run `./gradlew run` — you should see "Generate the Phonebook" printed.

**Next step:** [Defining The Schema](04-Defining-The-Schema)
