package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.api.process.schema.annotations.Concept
import org.codeblessing.sourceamazing.api.process.schema.annotations.StringFacet
import org.codeblessing.sourceamazing.api.process.schema.annotations.BooleanFacet
import org.codeblessing.sourceamazing.api.process.schema.annotations.IntFacet
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacetValue

@Concept(facets = [
    HtmlInputFieldConcept.FieldNameFacet::class,
    HtmlInputFieldConcept.RequiredFacet::class,
    HtmlInputFieldConcept.MaxFieldLengthFacet::class,
])
interface HtmlInputFieldConcept {

    @StringFacet
    interface FieldNameFacet

    @BooleanFacet
    interface RequiredFacet

    @IntFacet
    interface MaxFieldLengthFacet



    @QueryFacetValue(FieldNameFacet::class)
    fun getFieldName(): String

    @QueryFacetValue(RequiredFacet::class)
    fun isInputRequired(): Boolean

    @QueryFacetValue(MaxFieldLengthFacet::class)
    fun getMaxFieldLength(): Long

}