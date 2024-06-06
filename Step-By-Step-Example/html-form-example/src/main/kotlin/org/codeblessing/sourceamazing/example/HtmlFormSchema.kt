package org.codeblessing.sourceamazing.example


import org.codeblessing.sourceamazing.example.concepts.HtmlInputFieldConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept
import org.codeblessing.sourceamazing.schema.api.annotations.QueryConcepts
import org.codeblessing.sourceamazing.schema.api.annotations.Schema


@Schema(concepts = [
    HtmlPageConcept::class,
    HtmlPageSectionConcept::class,
    HtmlInputFieldConcept::class,
])
interface HtmlFormSchema {

    @QueryConcepts(conceptClasses = [HtmlPageConcept::class])
    fun getPageConcepts(): List<HtmlPageConcept>
}
