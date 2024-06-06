package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.schema.api.annotations.Concept
import org.codeblessing.sourceamazing.schema.api.annotations.QueryFacetValue
import org.codeblessing.sourceamazing.schema.api.annotations.ReferenceFacet
import org.codeblessing.sourceamazing.schema.api.annotations.StringFacet

@Concept(facets = [
    HtmlPageConcept.PageTitleFacet::class,
    HtmlPageConcept.SectionsFacet::class,
])
interface HtmlPageConcept {

    @StringFacet
    interface PageTitleFacet

    @ReferenceFacet(
        minimumOccurrences = 1,
        maximumOccurrences = Int.MAX_VALUE,
        referencedConcepts = [HtmlPageSectionConcept::class]
    )
    interface SectionsFacet

    @QueryFacetValue(PageTitleFacet::class)
    fun getHtmlPageTitle(): String

    @QueryFacetValue(SectionsFacet::class)
    fun getSectionsOfPage(): List<HtmlPageSectionConcept>
}