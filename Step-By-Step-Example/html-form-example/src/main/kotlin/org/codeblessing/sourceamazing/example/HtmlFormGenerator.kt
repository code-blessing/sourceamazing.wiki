package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.templates.HtmlPageTemplate
import java.nio.file.Path
import java.nio.file.Paths
import kotlin.io.path.writeText

object HtmlFormGenerator {
    private val outputDirectory: Path = Paths.get("WebContent")

    fun generateHtmlForms(
        htmlFormSchema: HtmlFormSchema,
    ) {
        htmlFormSchema.getPageConcepts().forEach { page ->
            val content = HtmlPageTemplate.createHtmlPageTemplate(page)
            val targetFile = outputDirectory.resolve("${page.getHtmlPageTitle()}.html")
            targetFile.writeText(content)
        }
    }
}
