package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.api.process.datacollection.builder.annotations.*
import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept
import org.codeblessing.sourceamazing.example.dsl.HtmlPageBuilder

@Builder
interface HtmlFormInputSchema {

    @BuilderMethod()
    @WithNewBuilder(HtmlPageBuilder::class)
    @NewConcept(concept = HtmlPageConcept::class, declareConceptAlias = "htmlPage")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlPage")
    fun addHtmlPage(@SetFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.PageTitleFacet::class)
                    pageTitle: String,
                    @InjectBuilder builder: HtmlPageBuilder.() -> Unit)
}