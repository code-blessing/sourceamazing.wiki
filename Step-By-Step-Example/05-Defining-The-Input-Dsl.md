## Writing builder/DSL interfaces

Write the first builder to build a HtmlPage concept:

```kotlin
package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.api.process.datacollection.annotations.*

@Builder
interface HtmlPageBuilder {

}
```

Then extend the `HtmlFormBuilder` with the following method:

```kotlin
...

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

...

```

Here a description about all the annotations:
* The `@BuilderMethod` is mandatory and has to be on each method of an interface annotated with `@Builder`
* The `@WithNewBuilder(HtmlPageBuilder::class)` annotation let the framework know, that this method should return
  (for builders) or inject (for DSLs) an instance of `HtmlPageBuilder`. Here we use DSL style, that is why the last parameter 
  of the method is `@InjectBuilder builder: HtmlPageBuilder.() -> Unit`.
* The `@NewConcept(concept = HtmlPageConcept::class, declareConceptAlias = "htmlPage")` annotation let 
  the framework know, that a new concept of type `HtmlPageConcept` is to be created. To later modify this 
  concept, we need an alias name, in this case "htmlPage".
* Each concept must have a unique identifier. This identifier is to be referenced by other concepts. If you do not want 
  your instance of the HTMLPageConcept to be referenced, you can tell the framework to create a random 
  concept identifier, using the `@SetRandomConceptIdentifierValue(conceptToModifyAlias = "htmlPage")` annotation.
  Mentioning the alias let the framework know, which concept is meant.

> **_Defining ConceptIdentifier_**
>
> Each concept must have a unique identifier. This is to reference other concepts.
>
> The `@SetRandomConceptIdentifierValue` annotation generates for you a random concept identifier.
> If you want to set the concept identifier manually, this can be done with
>
> ```
> fun addHtmlPage(@ConceptIdentifierValue("htmlPage") htmlPageConceptId: ConceptIdentifier, ...)
> ```
> or in its shorter form
> ```
> fun addHtmlPage(@ConceptIdentifierValue("htmlPage") htmlPageConceptId: String, ...)
> ```
>

* The `@SetFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.PageTitleFacet::class) pageTitle: String` 
part in the method forces the user of your `addHtmlPage` method to define the pageTitle directly when creating the HtmlPage concept.
* The `@ConceptBuilder builder: HtmlPageBuilder.() -> Unit` part will let the framework inject an 
implementation of the HtmlPageBuilder. To have a nice DSL feeling, this Builder is injected as the 
`this` parameter.

> **_Using the builder pattern_**  
> If you prefer the Builder pattern, you can leave away the last parameter
> `@ConceptBuilder builder: HtmlPageBuilder.() -> Unit` and instead return the `HtmlPageBuilder`.
>
> That would then look like this:
> ```
>     // ... same interface, same annotations ase above
>     fun addHtmlPage(@SetFacetValue(conceptToModifyAlias = "htmlPage", facetToModify = HtmlPageConcept.PageTitleFacet::class) pageTitle: String): HtmlPageBuilder
>
> ```

Now that we have the root input interface, we want to continue with the _HtmlPage_ builder:

```kotlin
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
```

Here, we again define methods to create a _HtmlPageSection_ concept instance.
As there was already a HtmlPageConcept created by the superior builder, we declare the alias under which 
we expect that concept. This is done here with `@ExpectedAliasFromSuperiorBuilder(conceptAlias = "htmlPage")`.

In this Builder is one new Annotation: The `@SetAliasConceptIdentifierReferenceFacetValue` annotation does 
the following: It changes a facet of an already created concept (in this case the `SectionNameFacet` of the superior/previously 
created HtmlPageConcept instance) defined by an alias (in this case "htmlPage") by adding a value 
to the facet defined with `facetToModify`. The value to add is a concept identifier specified with the alias `referencedConceptAlias`
(in this case "htmlSection").

Ok, that was complicated. In short: Add to the facet `SectionsFacet` of the "htmlPage" concept the concept identifier of "htmlSection".
As a result, the `SectionsFacet` of the concept under "htmlPage" points to the concept under "htmlSection".
Pointing to concepts only works for Facets of type `@ReferenceFacet`, not for simple type facets 
(`@StringFacet`, `@IntFacet`, `@BooleanFacet`, `@EnumFacet`).


Here the code for the last Builder:
```kotlin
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
```

What is new here is a method to only set a facet and not create a new child concept instance.
```kotlin
    @BuilderMethod
    fun setSectionName(
        @SetFacetValue("htmlSection", facetToModify = HtmlPageSectionConcept.SectionNameFacet::class)
        sectionName: String
    )
```

The other two methods `addInputField` create an instance of a _HtmlInputField_. As we define all data
by annotations on this two methods, no additional builder is needed.

The new annotations on this method are
```kotlin
@SetFixedBooleanFacetValue(conceptToModifyAlias = "htmlInputField", facetToModify = HtmlInputFieldConcept.RequiredFacet::class, value = true)
@SetFixedIntFacetValue(conceptToModifyAlias = "htmlInputField", facetToModify = HtmlInputFieldConcept.MaxFieldLengthFacet::class, value = 255)
```
These annotations define fix values (instead of values provided by method parameters) for some facets.

With this last builder, we are complete and can start using this DSLs/Builders.

## Using the builder/DSL interfaces

As defined at the beginning, we have on the `HtmlFormDataCollector` class the new method 
`collectHtmlFormInputData`. The only parameter of this method is our root DSL interface `HtmlFormBuilder`.

We can now use this interface to define a new HTML page, in this example to register a DNS domain.

```kotlin
    
    fun collectHtmlFormInputData(dataCollector: HtmlFormBuilder) {
        dataCollector.addHtmlPage("Domains") {
            addHtmlSection {
                setSectionName("Domain ")
                addInputField("DNS Domain Name", required = true, maxFieldLength = 255)
            }
            addHtmlSection("Domain Holder Information") {
                addInputField("firstname", required = true, maxFieldLength = 255)
                addInputField("lastname")
            }
        }
    }

```

## Next steps

Before we can start writing output templates, we have to introduce accessor methods to access 
the values we collected by the DSL.
