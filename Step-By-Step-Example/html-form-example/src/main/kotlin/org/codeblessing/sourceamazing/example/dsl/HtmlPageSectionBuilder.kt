package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.api.process.datacollection.builder.annotations.*
import org.codeblessing.sourceamazing.example.concepts.HtmlInputFieldConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept

@Builder
@ExpectedAliasFromSuperiorBuilder(conceptAlias = "htmlSection")
interface HtmlPageSectionBuilder {

    @BuilderMethod
    fun setSectionName(
        @SetFacetValue("htmlSection", facetToModify = HtmlPageSectionConcept.SectionNameFacet::class)
        sectionName: String?
    )

    @BuilderMethod
    @NewConcept(concept = HtmlInputFieldConcept::class, declareConceptAlias = "htmlInputField")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlInputField")
    fun addInputField(
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.FieldNameFacet::class) fieldName: String,
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.RequiredFacet::class) required: Boolean = true,
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.MaxFieldLengthFacet::class) maxFieldLength: Long = 255,
    )

    @BuilderMethod
    @NewConcept(concept = HtmlInputFieldConcept::class, declareConceptAlias = "htmlInputField")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlInputField")
    @SetFixedBooleanFacetValue(conceptToModifyAlias = "htmlInputField", facetToModify = HtmlInputFieldConcept.RequiredFacet::class, value = true)
    @SetFixedIntFacetValue(conceptToModifyAlias = "htmlInputField", facetToModify = HtmlInputFieldConcept.MaxFieldLengthFacet::class, value = 255)
    fun addInputField(
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.FieldNameFacet::class) fieldName: String,
    )

}