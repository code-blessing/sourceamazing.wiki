package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.builder.api.BuilderApi
import org.codeblessing.sourceamazing.example.dsl.PhonebookDsl
import org.codeblessing.sourceamazing.example.schema.EmployeePhonebook
import org.codeblessing.sourceamazing.schema.api.SchemaApi

fun main() {

    // collect the input data using SourceAmazing and receive an instance of EmployeePhonebook
    // to query the collected data
    val phonebook: EmployeePhonebook = SchemaApi.withSchema(EmployeePhonebook::class) { schemaContext ->
        BuilderApi.withBuilder(schemaContext, PhonebookDsl::class) { phonebookDsl ->
            PhonebookDataCollector.collectPhonebookData(phonebookDsl)
        }
    }

    // Use the collected data to generate the phonebook output
    PhonebookGenerator.generatePhonebook(phonebook)
}
