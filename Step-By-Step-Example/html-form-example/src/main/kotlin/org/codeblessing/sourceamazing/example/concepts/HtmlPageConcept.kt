package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.api.process.schema.annotations.Concept
import org.codeblessing.sourceamazing.api.process.schema.annotations.Facet
import org.codeblessing.sourceamazing.api.process.schema.annotations.FacetType
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacet

@Concept(facets = [
    HtmlPageConcept.PageTitleFacet::class,
    HtmlPageConcept.SectionsFacet::class,
])
interface HtmlPageConcept {

    @Facet(FacetType.TEXT)
    interface PageTitleFacet

    @Facet(
        FacetType.REFERENCE,
        minimumOccurrences = 1,
        maximumOccurrences = Int.MAX_VALUE,
        referencedConcepts = [HtmlPageSectionConcept::class]
    )
    interface SectionsFacet

    @QueryFacet(PageTitleFacet::class)
    fun getHtmlPageTitle(): String

    @QueryFacet(SectionsFacet::class)
    fun getSectionsOfPage(): List<HtmlPageSectionConcept>
}