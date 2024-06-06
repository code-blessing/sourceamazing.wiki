## Defining the Domain Schema with Kotlin interfaces

Let us define the main concepts as kotlin interfaces with help 
of some annotations provided by SourceAmazing.

First we define the root of all concepts, the domain schema. 
This root is annotated with a `@Schema` annotation.

```kotlin
package org.codeblessing.sourceamazing.example


import org.codeblessing.sourceamazing.example.concepts.HtmlInputFieldConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept
import org.codeblessing.sourceamazing.schema.api.annotations.QueryConcepts
import org.codeblessing.sourceamazing.schema.api.annotations.Schema


@Schema(concepts = [
    HtmlPageConcept::class,
    HtmlPageSectionConcept::class,
    HtmlInputFieldConcept::class,
])
interface HtmlFormSchema {

  // currently no query functions defined
}
```

The schema points to the first concept `HtmlPageConcept`.
That will define the HTML page concept as a kotlin interface. 
Each concept is annotated with the `@Concept` annotation. 
The facets of a concept are annotated with the `@StringFacet`, 
`@BooleanFacet`,`@IntFacet`,`@EnumFacet` and the `@ReferenceFacet` 
annotations.

```kotlin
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
}
```
Same as before with the page concept, we define the section concept and its facets: 

```kotlin
package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.schema.api.annotations.Concept
import org.codeblessing.sourceamazing.schema.api.annotations.QueryFacetValue
import org.codeblessing.sourceamazing.schema.api.annotations.ReferenceFacet
import org.codeblessing.sourceamazing.schema.api.annotations.StringFacet

@Concept(facets = [
    HtmlPageSectionConcept.SectionNameFacet::class,
    HtmlPageSectionConcept.FieldsFacet::class,
])
interface HtmlPageSectionConcept {

    @StringFacet(minimumOccurrences = 0)
    interface SectionNameFacet

    @ReferenceFacet(
        minimumOccurrences = 0,
        maximumOccurrences = 10,
        referencedConcepts = [HtmlInputFieldConcept::class]
    )
    interface FieldsFacet
}
```

To declare a facets as not mandatory (=nullable), just overwrite the 
`minimumOccurrences = 1`. By default, a facet can and must have exactly 
1 value.

The `FieldsFacet` facet defines zero up to ten pointers/references to 
the concept defined in the interface `HtmlInputFieldConcept`.

As the last concept, we define the concept for an HTML input field and 
its facets:

```kotlin
package org.codeblessing.sourceamazing.example.concepts

import org.codeblessing.sourceamazing.schema.api.annotations.BooleanFacet
import org.codeblessing.sourceamazing.schema.api.annotations.Concept
import org.codeblessing.sourceamazing.schema.api.annotations.IntFacet
import org.codeblessing.sourceamazing.schema.api.annotations.QueryFacetValue
import org.codeblessing.sourceamazing.schema.api.annotations.StringFacet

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

}
```
Note: It doesn't matter how you name your interfaces, only the annotation counts!

## Next steps

As we have the concepts and its facets defined, we should write a DSL 
to easily maintain the input data.
 
