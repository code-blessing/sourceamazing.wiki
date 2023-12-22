package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.api.process.schema.annotations.Concept
import org.codeblessing.sourceamazing.api.process.schema.annotations.StringFacet
import org.codeblessing.sourceamazing.api.process.schema.annotations.ReferenceFacet
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacetValue

@Concept(facets = [
    HtmlPageSectionConcept.SectionNameFacet::class,
    HtmlPageSectionConcept.FieldsFacet::class,
])
interface HtmlPageSectionConcept {

    @StringFacet(minimumOccurrences = 0)
    interface SectionNameFacet

    @ReferenceFacet(
        minimumOccurrences = 0,
        maximumOccurrences = 10,
        referencedConcepts = [HtmlInputFieldConcept::class]
    )
    interface FieldsFacet

    @QueryFacetValue(SectionNameFacet::class)
    fun getSectionName(): String?

    @QueryFacetValue(FieldsFacet::class)
    fun getFieldsInSection(): List<HtmlInputFieldConcept>
}