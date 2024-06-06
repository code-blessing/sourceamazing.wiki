package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.builder.api.annotations.Builder
import org.codeblessing.sourceamazing.builder.api.annotations.BuilderMethod
import org.codeblessing.sourceamazing.builder.api.annotations.ExpectedAliasFromSuperiorBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.NewConcept
import org.codeblessing.sourceamazing.builder.api.annotations.SetAliasConceptIdentifierReferenceFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetFixedBooleanFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetFixedIntFacetValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetRandomConceptIdentifierValue
import org.codeblessing.sourceamazing.example.concepts.HtmlInputFieldConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept

@Builder
@ExpectedAliasFromSuperiorBuilder(conceptAlias = "htmlSection")
interface HtmlPageSectionBuilder {

    @BuilderMethod
    fun setSectionName(
        @SetFacetValue("htmlSection", facetToModify = HtmlPageSectionConcept.SectionNameFacet::class)
        sectionName: String
    )

    @BuilderMethod
    @NewConcept(concept = HtmlInputFieldConcept::class, declareConceptAlias = "htmlInputField")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlInputField")
    @SetAliasConceptIdentifierReferenceFacetValue(conceptToModifyAlias = "htmlSection", facetToModify = HtmlPageSectionConcept.FieldsFacet::class, referencedConceptAlias = "htmlInputField")
    fun addInputField(
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.FieldNameFacet::class) fieldName: String,
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.RequiredFacet::class) required: Boolean = true,
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.MaxFieldLengthFacet::class) maxFieldLength: Int = 255,
    )

    @BuilderMethod
    @NewConcept(concept = HtmlInputFieldConcept::class, declareConceptAlias = "htmlInputField")
    @SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlInputField")
    @SetAliasConceptIdentifierReferenceFacetValue(conceptToModifyAlias = "htmlSection", facetToModify = HtmlPageSectionConcept.FieldsFacet::class, referencedConceptAlias = "htmlInputField")
    @SetFixedBooleanFacetValue(conceptToModifyAlias = "htmlInputField", facetToModify = HtmlInputFieldConcept.RequiredFacet::class, value = true)
    @SetFixedIntFacetValue(conceptToModifyAlias = "htmlInputField", facetToModify = HtmlInputFieldConcept.MaxFieldLengthFacet::class, value = 255)
    fun addInputField(
        @SetFacetValue(conceptToModifyAlias = "htmlInputField", HtmlInputFieldConcept.FieldNameFacet::class) fieldName: String,
    )

}