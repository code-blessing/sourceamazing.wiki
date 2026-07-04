## Writing builder/DSL interfaces

Now we define the builder interfaces that let us collect data in a
type-safe, DSL-like manner. Builders are Kotlin interfaces annotated
with SourceAmazing annotations. SourceAmazing creates dynamic
implementations of these interfaces at runtime.

### The root builder: `PhonebookDsl`

Write the root builder interface:

```kotlin
package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.builder.api.annotations.Builder
import org.codeblessing.sourceamazing.builder.api.annotations.BuilderMethod
import org.codeblessing.sourceamazing.builder.api.annotations.ExpectedClazzModelFromSuperiorBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.InjectBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.NewClazzModel
import org.codeblessing.sourceamazing.builder.api.annotations.SetAsValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetClazzModelOfAlias
import org.codeblessing.sourceamazing.example.schema.Employee
import org.codeblessing.sourceamazing.example.schema.EmployeePhonebook

@Builder
@ExpectedClazzModelFromSuperiorBuilder(clazz = EmployeePhonebook::class, alias = "root")
interface PhonebookDsl {

    @BuilderMethod
    @NewClazzModel(clazz = Employee::class, alias = "employee")
    @SetClazzModelOfAlias(alias = "root", clazzProperty = "employees", referencedAlias = "employee")
    fun employee(
        @SetAsValue(alias = "employee", clazzProperty = "employeeName") name: String,
        @InjectBuilder builder: EmployeeDsl.() -> Unit,
    ): PhonebookDsl
}
```

Here a description about all the annotations:

* The `@Builder` is mandatory and marks the interface as a builder interface.
  SourceAmazing will create a dynamic implementation of this interface.

* The `@ExpectedClazzModelFromSuperiorBuilder(clazz = EmployeePhonebook::class, alias = "root")`
  annotation declares that this builder expects an existing model of type
  `EmployeePhonebook` to be accessible with the alias "root". Since this is
  the root builder, SourceAmazing provides the root model automatically.

* The `@BuilderMethod` is mandatory on each abstract method of a builder interface.
  It tells the framework that this method should be dynamically implemented.

* The `@NewClazzModel(clazz = Employee::class, alias = "employee")` annotation
  tells the framework to create a new empty model of type `Employee` each time
  this method is called. The new model is accessible with the alias "employee".

* The `@SetClazzModelOfAlias(alias = "root", clazzProperty = "employees", referencedAlias = "employee")`
  annotation adds the newly created "employee" model to the "employees" property
  of the "root" model (the `EmployeePhonebook`).

* The `@SetAsValue(alias = "employee", clazzProperty = "employeeName") name: String`
  part assigns the method parameter `name` to the "employeeName" property of the
  "employee" model.

* The `@InjectBuilder builder: EmployeeDsl.() -> Unit` part will let the framework
  inject an implementation of the `EmployeeDsl`. To have a nice DSL feeling, this
  Builder is injected as the `this` parameter of the lambda.

> **_Using the builder pattern_**
> If you prefer the Builder pattern instead of the DSL pattern, you can leave away
> the last parameter `@InjectBuilder builder: EmployeeDsl.() -> Unit` and instead
> return the `EmployeeDsl` type.
>
> That would then look like this:
> ```kotlin
>     // ... same interface, same annotations as above
>     fun employee(
>         @SetAsValue(alias = "employee", clazzProperty = "employeeName") name: String,
>     ): EmployeeDsl
> ```

### The nested builder: `EmployeeDsl`

Now that we have the root builder, we define a nested builder for
adding phone numbers to an employee:

```kotlin
package org.codeblessing.sourceamazing.example.dsl

import org.codeblessing.sourceamazing.builder.api.annotations.Builder
import org.codeblessing.sourceamazing.builder.api.annotations.BuilderMethod
import org.codeblessing.sourceamazing.builder.api.annotations.ExpectedClazzModelFromSuperiorBuilder
import org.codeblessing.sourceamazing.builder.api.annotations.NewClazzModel
import org.codeblessing.sourceamazing.builder.api.annotations.SetAsValue
import org.codeblessing.sourceamazing.builder.api.annotations.SetClazzModelOfAlias
import org.codeblessing.sourceamazing.example.schema.Employee
import org.codeblessing.sourceamazing.example.schema.PhoneNumber
import org.codeblessing.sourceamazing.example.schema.PhoneTypeEnum

@Builder
@ExpectedClazzModelFromSuperiorBuilder(clazz = Employee::class, alias = "employee")
interface EmployeeDsl {

    @BuilderMethod
    @NewClazzModel(clazz = PhoneNumber::class, alias = "phoneEntry")
    @SetClazzModelOfAlias(alias = "employee", clazzProperty = "phoneNumbers", referencedAlias = "phoneEntry")
    fun phoneNumber(
        @SetAsValue(alias = "phoneEntry", clazzProperty = "phoneType") type: PhoneTypeEnum,
        @SetAsValue(alias = "phoneEntry", clazzProperty = "phoneNumber") phoneNumber: String,
    ): EmployeeDsl
}
```

Here, we again define a method to create a `PhoneNumber` model instance.
As there was already an `Employee` model created by the superior builder,
we declare it using
`@ExpectedClazzModelFromSuperiorBuilder(clazz = Employee::class, alias = "employee")`.

The `@NewClazzModel` creates a new `PhoneNumber` model, and the
`@SetClazzModelOfAlias` adds it to the "phoneNumbers" property of the
"employee" model.

All facet values (phone type and phone number) are set directly via
method parameters using `@SetAsValue`.

> **_Using fixed values_**
>
> If you want to define fixed/default values instead of values provided
> by method parameters, you can use annotations like:
> ```kotlin
> @SetFixedBooleanValue(alias = "myModel", clazzProperty = "isActive", value = true)
> @SetFixedIntValue(alias = "myModel", clazzProperty = "maxCount", value = 255)
> @SetFixedStringValue(alias = "myModel", clazzProperty = "status", value = "active")
> ```
> These annotations define fixed values on method level instead of
> values provided by method parameters.

## Using the builder/DSL interfaces

Now we update the `PhonebookEntryPoint.kt` to wire the builder with
SourceAmazing, and use it in the `PhonebookDataCollector`.

First, update the `PhonebookDataCollector`:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.dsl.PhonebookDsl

object PhonebookDataCollector {

    fun collectPhonebookData(dataCollector: PhonebookDsl) {
        dataCollector
            .employee("John Smith") {
                phoneNumber(PhoneTypeEnum.MOBILE, "+41-123-45-67")
                phoneNumber(PhoneTypeEnum.LANDLINE, "+41-345-67-89")
            }
            .employee("Maggie Smith") {
                phoneNumber(PhoneTypeEnum.FAX, "+1-258-987-65-43")
            }
    }
}

```

Then update the `PhonebookEntryPoint.kt`:

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.builder.api.BuilderApi
import org.codeblessing.sourceamazing.example.dsl.PhonebookDsl
import org.codeblessing.sourceamazing.schema.api.SchemaApi

fun main() {

    // collect the input data using SourceAmazing and receive an instance of EmployeePhonebook
    // to query the collected data
    val phonebook: EmployeePhonebook = SchemaApi.withSchema(EmployeePhonebook::class) { schemaContext ->
        BuilderApi.withBuilder(schemaContext, PhonebookDsl::class) { phonebookDsl ->
            PhonebookDataCollector.collectPhonebookData(phonebookDsl)
        }
    }

    // Use the collected data to generate the phonebook output
    PhonebookGenerator.generatePhonebook(phonebook)
}

```

With `BuilderApi.withBuilder(schemaContext, PhonebookDsl::class)`, you declare a
builder interface and SourceAmazing creates dynamically an implementation for that
interface and passes it back to you (as lambda parameter `{ phonebookDsl -> }`).
This provided `phonebookDsl` instance can then be used to add data to your
data model.

## See also

- [Builder Annotations Guide](../Reference/Builder-Annotations-Guide) — complete annotation reference, alias system, DSL vs builder style
- [Data Collection API Guide](../Reference/Data-Collection-API-Guide) — the low-level API for programmatic data collection without builders

## Next steps

Now that we have the input data collected, we should write some templates
to generate the phonebook output.

**Next step:** [Defining The Output](06-Defining-The-Output)
