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