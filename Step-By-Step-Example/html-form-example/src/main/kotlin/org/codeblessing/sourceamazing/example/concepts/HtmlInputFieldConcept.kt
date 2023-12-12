package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.api.process.schema.annotations.Concept
import org.codeblessing.sourceamazing.api.process.schema.annotations.Facet
import org.codeblessing.sourceamazing.api.process.schema.annotations.FacetType
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacet

@Concept(facets = [
    HtmlInputFieldConcept.FieldNameFacet::class,
    HtmlInputFieldConcept.RequiredFacet::class,
    HtmlInputFieldConcept.MaxFieldLengthFacet::class,
])
interface HtmlInputFieldConcept {

    @Facet(FacetType.TEXT)
    interface FieldNameFacet

    @Facet(FacetType.BOOLEAN)
    interface RequiredFacet

    @Facet(FacetType.NUMBER)
    interface MaxFieldLengthFacet



    @QueryFacet(FieldNameFacet::class)
    fun getFieldName(): String

    @QueryFacet(RequiredFacet::class)
    fun isInputRequired(): Boolean

    @QueryFacet(MaxFieldLengthFacet::class)
    fun getMaxFieldLength(): Long

}