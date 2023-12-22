## Defining methods to access the concepts

To get the data that was filled-in with help of the DSL/Builders, we can define 
methods on the DomainSchema class.

Change the `HtmlFormDomainSchema` interface by adding this method:

```
    @QueryConcepts(conceptClasses = [HtmlPageConcept::class])
    fun getPageConcepts(): List<HtmlPageConcept>
```
This will collect all HtmlPageConcepts and return them as a list.

The full `HtmlFormDomainSchema` should look like this:

```
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.api.process.schema.annotations.Schema
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryConcepts

import org.codeblessing.sourceamazing.example.concepts.HtmlPageConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlPageSectionConcept
import org.codeblessing.sourceamazing.example.concepts.HtmlInputFieldConcept


@Schema(concepts = [
    HtmlPageConcept::class,
    HtmlPageSectionConcept::class,
    HtmlInputFieldConcept::class,
])
interface HtmlFormDomainSchema {

    @QueryConcepts(conceptClasses = [HtmlPageConcept::class])
    fun getPageConcepts(): List<HtmlPageConcept>
}
```

## Defining methods to access the facets of a concept
On the returned concept interfaces, you can specify methods to access the facet values. 
Here are the three concept classes with the additional accessor methods 
(the methods with `@QueryFacetValue`):

The `HtmlPageConcept` concept interface:
```
...
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacetValue
...

interface HtmlPageConcept {
...
    @QueryFacetValue(PageTitleFacet::class)
    fun getHtmlPageTitle(): String

    @QueryFacetValue(SectionsFacet::class)
    fun getSectionsOfPage(): List<HtmlPageSectionConcept>
}
```

The `HtmlPageSectionConcept` concept interface:
```
...
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacetValue
...

interface HtmlPageSectionConcept {
...
    @QueryFacetValue(SectionNameFacet::class)
    fun getSectionName(): String?

    @QueryFacetValue(FieldsFacet::class)
    fun getFieldsInSection(): List<HtmlInputFieldConcept>
}
```


The `HtmlInputFieldConcept` concept interface:
```
...
import org.codeblessing.sourceamazing.api.process.schema.query.annotations.QueryFacetValue
...

interface HtmlInputFieldConcept {
...
    @QueryFacetValue(FieldNameFacet::class)
    fun getFieldName(): String

    @QueryFacetValue(RequiredFacet::class)
    fun isInputRequired(): Boolean

    @QueryFacetValue(MaxFieldLengthFacet::class)
    fun getMaxFieldLength(): Int
}
```
You can define for one facet as many methods as you want. If you know that there is only 
one value define (`minimumOccurrences = 1, maximumOccurrences = 1`), you can return this 
type as single type, like `String`. When an optional value is defined 
(`minimumOccurrences = 0, maximumOccurrences = 1`), you may return a nullable single type, 
like `String?`. And if more than one value is accepted, than 
you should use a List or a Set of this type, e.g. `List<String>`

## Next steps

Now that we have the input data and can access that, we should write some templates to generate HTML pages.