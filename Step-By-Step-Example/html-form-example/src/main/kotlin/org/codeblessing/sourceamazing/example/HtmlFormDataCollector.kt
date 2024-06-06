package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.dsl.HtmlFormBuilder

object HtmlFormDataCollector {
    fun collectHtmlFormInputData(dataCollector: HtmlFormBuilder) {
        dataCollector.addHtmlPage("Domains") {
            addHtmlSection {
                setSectionName("Domain ")
                addInputField("DNS Domain Name", required = true, maxFieldLength = 255)
            }
            addHtmlSection("Domain Holder Information") {
                addInputField("firstname", required = true, maxFieldLength = 255)
                addInputField("lastname")
            }
        }
    }
}
