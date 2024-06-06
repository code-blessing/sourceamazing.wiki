package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.builder.api.annotations.Builder
import org.codeblessing.sourceamazing.builder.api.annotations.BuilderMethod
import org.codeblessing.sourceamazing.builder.api.annotations.ExpectedAliasFromSuperiorBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.IgnoreNullFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.InjectBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.NewConcept
import org.codeblessing.sourceamazing.builder.api.annotations.SetAliasConceptIdentifierReferenceFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetRandomConceptIdentifierValue
import org.codeblessing.sourceamazing.builder.api.annotations.WithNewBuilder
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
        @InjectBuilder
        builder: HtmlPageSectionBuilder.() -> Unit
    )

    @BuilderMethod
    @WithNewBuilder(HtmlPageSectionBuilder::class)
    @NewConcept(concept = HtmlPageSectionConcept::class, declareConceptAlias = "htmlSection")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlSection")
    @SetAliasConceptIdentifierReferenceFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.SectionsFacet::class, referencedConceptAlias = "htmlSection")
    fun addHtmlSection(
        @SetFacetValue(conceptToModifyAlias = "htmlSection", facetToModify = HtmlPageSectionConcept.SectionNameFacet::class)
        @IgnoreNullFacetValue
        sectionName: String?,

        @InjectBuilder
        builder: HtmlPageSectionBuilder.() -> Unit
    )

}