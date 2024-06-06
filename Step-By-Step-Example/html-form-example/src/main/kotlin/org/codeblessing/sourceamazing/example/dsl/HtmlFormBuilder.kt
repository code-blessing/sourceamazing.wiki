package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.builder.api.annotations.Builder
import org.codeblessing.sourceamazing.builder.api.annotations.BuilderMethod
import org.codeblessing.sourceamazing.builder.api.annotations.InjectBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.NewConcept
import org.codeblessing.sourceamazing.builder.api.annotations.SetFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetRandomConceptIdentifierValue
import org.codeblessing.sourceamazing.builder.api.annotations.WithNewBuilder
import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept

@Builder
interface HtmlFormBuilder {

    @BuilderMethod()
    @WithNewBuilder(HtmlPageBuilder::class)
    @NewConcept(concept = HtmlPageConcept::class, declareConceptAlias = "htmlPage")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlPage")
    fun addHtmlPage(

        @SetFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.PageTitleFacet::class)
        pageTitle: String,

        @InjectBuilder
        builder: HtmlPageBuilder.() -> Unit
    )
}