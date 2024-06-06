## Using the kotlin concept interfaces to fill the templates

Create a kotlin file like the one below.
The method receives the previously defined kotlin interface
`HTMLPageConcept` and writes an HTML page as a String.

There is no magic in this method, you just access the accessor methods
that we defined on the concept interfaces with help of the
`@Query...`-annotations.

```
package org.codeblessing.sourceamazing.example.templates

import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept

object HtmlPageTemplate {

    fun createHtmlPageTemplate(htmlPageConcept: HtmlPageConcept): String {
        val sb =  StringBuilder()
        sb.append("<!DOCTYPE html>\n")
        sb.append("<html  lang=\"en\">\n")
        sb.append("  <head><title>${htmlPageConcept.getHtmlPageTitle()}</title></head>\n")
        sb.append("<body>\n")
        sb.append("<form>\n")
        htmlPageConcept.getSectionsOfPage().forEach { htmlSection ->
            sb.append("  <section>\n")
            htmlSection.getSectionName()?.let {sectionTitle ->
                sb.append("    <h2>${sectionTitle}</h2>\n")
            }
            htmlSection.getFieldsInSection().forEach { htmlInputField ->
                sb.append("    <label for='${htmlInputField.getFieldName()}'>${htmlInputField.getFieldName()}</label>\n")
                sb.append("    <input id='${htmlInputField.getFieldName()}' type='text' ${if (htmlInputField.isInputRequired()) "required" else ""} maxlength='${htmlInputField.getMaxFieldLength()}' />\n")
            }
            sb.append("  </section>\n")
        }
        sb.append("</form>\n")
        sb.append("</body>\n")
        sb.append("</html>\n")
        return sb.toString()
    }
}

```
As you can see in the example above, you can access the data in a type-safe 
way using our interfaces.

## Write the HTML files

We already created the file `HtmlFormGenerator` with the method
`generateHtmlForms(htmlFormSchema: HtmlFormSchema)`.

We will now extend the method to write an HTML page as a String into files.

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.templates.HtmlPageTemplate
import java.nio.file.Path
import java.nio.file.Paths
import kotlin.io.path.writeText

object HtmlFormGenerator {
    private val outputDirectory: Path = Paths.get("WebContent")

    fun generateHtmlForms(htmlFormSchema: HtmlFormSchema) {
        htmlFormSchema.getPageConcepts().forEach { page ->
            val content = HtmlPageTemplate.createHtmlPageTemplate(page)
            val targetFile = outputDirectory.resolve("${page.getHtmlPageTitle()}.html")
            targetFile.writeText(content)
        }
    }
}

```
The code should be easy to read. We fetch all `HtmlPageConcept` instances and 
define with help of it the HTML file path and the content of the HTML file.
Then we write this file to the file system using some kotlin functions.

### Run the code generator time

Run your code generator again using the gradle command line:
```shell
./gradlew run
```

As a result, you should have in the directory _WebContent_ one HTML file 
_Domains.html_ generated.
Play around by adding some more HTML page definitions into the DSL and 
extend the model with more concepts and facets.

## You finished this tutorial successfully

Congratulation! Your code generation journey with more sophisticated beautiful 
code has started right now.