package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.api.process.schema.annotations.Concept
import org.codeblessing.sourceamazing.api.process.schema.annotations.Facet
import org.codeblessing.sourceamazing.api.process.schema.annotations.FacetType
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacet

@Concept(facets = [
    HtmlPageSectionConcept.SectionNameFacet::class,
    HtmlPageSectionConcept.FieldsFacet::class,
])
interface HtmlPageSectionConcept {

    @Facet(FacetType.TEXT, minimumOccurrences = 0)
    interface SectionNameFacet

    @Facet(
        FacetType.REFERENCE,
        minimumOccurrences = 0,
        maximumOccurrences = 10,
        referencedConcepts = [HtmlInputFieldConcept::class]
    )
    interface FieldsFacet

    @QueryFacet(SectionNameFacet::class)
    fun getSectionName(): String?

    @QueryFacet(FieldsFacet::class)
    fun getFieldsInSection(): List<HtmlInputFieldConcept>
}