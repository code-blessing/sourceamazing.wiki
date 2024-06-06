Instead of using the Kotlin DSL/Builders to collect data, SourceAmazing provides 
additionally support to read data from XML.

## Using XML as input source

To use an XML file as source input, extend the `main` method of the
`HtmlFormEntryPoint.kt` fill with following lines inside the `withSchema` lambda:

```kotlin
        val xmlFilePath = Paths.get("./html-form-data.xml")
        XmlSchemaApi.createXsdSchemaAndReadXmlFile(schemaContext, xmlFilePath)

```

The whole file code will look like this:
```kotlin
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

```

### Run the code generator time

Run your code generator again using the gradle command line:
```
./gradlew run
```
This should end with an error like `File ./html-form-data.xml does not exists`.
But a new schema file has been created at `./schema/sourceamazing-xml-schema.xsd`.

Create the file `html-form-data.xml` with the following content:

```xml

<?xml version="1.0" encoding="utf-8" ?>
<sourceamazing xmlns="https://codeblessing.org/sourceamazing/sourceamazing-xml-schema"
               xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
               xsi:schemaLocation="https://codeblessing.org/sourceamazing/sourceamazing-xml-schema ./schema/sourceamazing-xml-schema.xsd">
    <definitions>
    </definitions>
</sourceamazing>
```
If you run gradle again, it should end successfully.

Now, you can add data to the XML file. Use an editor that supports XSD to benefit from the 
guidance provided by the generated XSD schema.

```xml
    <definitions>
        <htmlPageConcept pageTitleFacet="Addresses">
            <sectionsFacet>
                <htmlPageSectionConcept sectionNameFacet="Identification">
                    <fieldsFacet>
                        <htmlInputFieldConcept fieldNameFacet="Firstname" requiredFacet="false" maxFieldLengthFacet="750" />
                        <htmlInputFieldConcept fieldNameFacet="Lastname" requiredFacet="true" maxFieldLengthFacet="1000" />
                    </fieldsFacet>
                </htmlPageSectionConcept>
                <htmlPageSectionConcept sectionNameFacet="Address Info">
                    <fieldsFacet>
                        <htmlInputFieldConcept fieldNameFacet="Firstname" requiredFacet="true" maxFieldLengthFacet="1024" />
                        <htmlInputFieldConcept fieldNameFacet="Lastname" requiredFacet="false" maxFieldLengthFacet="1024" />
                    </fieldsFacet>
                </htmlPageSectionConcept>
            </sectionsFacet>
        </htmlPageConcept>
    </definitions>

```

Run your code generator again using the gradle command line:
```
./gradlew run
```
You will see, that the data from your XML file has found its way into your HTML directory `WebContent`.