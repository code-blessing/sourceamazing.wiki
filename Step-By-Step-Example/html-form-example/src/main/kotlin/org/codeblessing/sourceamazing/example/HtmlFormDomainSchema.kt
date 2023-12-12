package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.api.process.schema.annotations.Schema
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryConcepts

import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlInputFieldConcept


@Schema(concepts = [
    HtmlPageConcept::class,
    HtmlPageSectionConcept::class,
    HtmlInputFieldConcept::class,
])
interface HtmlFormDomainSchema {

    @QueryConcepts(conceptClasses = [HtmlPageConcept::class])
    fun getPageConcepts(): List<HtmlPageConcept>
}
