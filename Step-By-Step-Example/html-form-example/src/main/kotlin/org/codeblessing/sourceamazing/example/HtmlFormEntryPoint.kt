package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.builder.api.BuilderApi
import org.codeblessing.sourceamazing.example.dsl.HtmlFormBuilder
import org.codeblessing.sourceamazing.schema.api.SchemaApi
import org.codeblessing.sourceamazing.xmlschema.api.XmlSchemaApi
import java.nio.file.Paths

fun main() {

    // collect the input data using SourceAmazing and receive an instance of HtmlFormSchema
    // to query the collected data
    val htmlForms: HtmlFormSchema = SchemaApi.withSchema(HtmlFormSchema::class) { schemaContext ->
        val xmlFilePath = Paths.get("./html-form-data.xml")
        XmlSchemaApi.createXsdSchemaAndReadXmlFile(schemaContext, xmlFilePath)

        BuilderApi.withBuilder(schemaContext, HtmlFormBuilder::class) { htmlFormBuilder ->
            HtmlFormDataCollector.collectHtmlFormInputData(htmlFormBuilder)
        }
    }

    // Use the collected data to generate the HTML templates
    HtmlFormGenerator.generateHtmlForms(htmlForms)
}