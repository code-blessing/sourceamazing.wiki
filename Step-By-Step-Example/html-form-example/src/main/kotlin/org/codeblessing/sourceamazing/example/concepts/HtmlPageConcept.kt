package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.api.process.schema.annotations.Concept
import org.codeblessing.sourceamazing.api.process.schema.annotations.StringFacet
import org.codeblessing.sourceamazing.api.process.schema.annotations.ReferenceFacet
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacetValue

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