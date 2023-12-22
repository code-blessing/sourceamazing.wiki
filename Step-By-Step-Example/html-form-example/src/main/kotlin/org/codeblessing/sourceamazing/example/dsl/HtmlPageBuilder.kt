package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.api.process.datacollection.builder.annotations.*
import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept

@Builder
@ExpectedAliasFromSuperiorBuilder(conceptAlias = "htmlPage")
interface HtmlPageBuilder {

    @BuilderMethod
    @WithNewBuilder(HtmlPageSectionBuilder::class)
    @NewConcept(concept = HtmlPageSectionConcept::class, declareConceptAlias = "htmlSection")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlSection")
    @SetAliasConceptIdentifierReferenceFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.SectionsFacet::class, referencedConceptAlias = "htmlSection")
    fun addHtmlSection(
        @InjectBuilder builder: HtmlPageSectionBuilder.() -> Unit
    )

    @BuilderMethod
    @WithNewBuilder(HtmlPageSectionBuilder::class)
    @NewConcept(concept = HtmlPageSectionConcept::class, declareConceptAlias = "htmlSection")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlSection")
    @SetAliasConceptIdentifierReferenceFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.SectionsFacet::class, referencedConceptAlias = "htmlSection")
    fun addHtmlSection(
        @SetFacetValue(conceptToModifyAlias = "htmlSection", facetToModify = HtmlPageSectionConcept.SectionNameFacet::class) sectionName: String,
        @InjectBuilder builder: HtmlPageSectionBuilder.() -> Unit
    )

}