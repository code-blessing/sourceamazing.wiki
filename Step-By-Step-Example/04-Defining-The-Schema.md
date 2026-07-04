## Defining the Data Model with Kotlin classes

Let us define the data model as plain Kotlin data classes and interfaces.

> In SourceAmazing 4.x, the data model is defined using **regular Kotlin
> classes and interfaces** -- no special annotations are needed on the
> schema classes!

First we define the root of our data model. This is the class that we
pass to `SchemaApi.withSchema(...)`:

```kotlin
package org.codeblessing.sourceamazing.example.schema

data class EmployeePhonebook(val employees: List<Employee>)
```

The `EmployeePhonebook` has a single property `employees` that holds
a list of `Employee` instances.

Next, we define the `Employee` class:

```kotlin
package org.codeblessing.sourceamazing.example.schema

data class Employee(val employeeName: String, val phoneNumbers: List<PhoneNumber>)
```

Each `Employee` has a name and a list of phone numbers.

For the `PhoneNumber`, we use an interface. SourceAmazing supports
both `data class` and `interface` for schema definitions. When using
an interface, SourceAmazing will create a dynamic proxy implementation
at runtime:

```kotlin
package org.codeblessing.sourceamazing.example.schema

interface PhoneNumber {
    val phoneType: PhoneTypeEnum
    val phoneNumber: String
}
```

And finally, the enum for the phone type:

```kotlin
package org.codeblessing.sourceamazing.example.schema

enum class PhoneTypeEnum {
    MOBILE,
    LANDLINE,
    FAX,
}
```

That's it! SourceAmazing will analyze these classes via Kotlin reflection
and automatically build a schema from them. The properties define the
structure, and the types are validated automatically.

Note: You can use `data class`, `interface`, or a mix of both.
Use `data class` when all properties are known at compile time.
Use `interface` when you want SourceAmazing to create dynamic proxy
implementations.

## Accessing the data

Since the schema is defined with plain Kotlin classes and interfaces,
you access the collected data directly through normal Kotlin properties.
There are no special annotations needed for data access:

```kotlin
val phonebook: EmployeePhonebook = SchemaApi.withSchema(EmployeePhonebook::class) { ... }

phonebook.employees.forEach { employee ->
    println(employee.employeeName)
    employee.phoneNumbers.forEach { phone ->
        println("  ${phone.phoneType}: ${phone.phoneNumber}")
    }
}
```

## Next steps

As we have the data model defined, we should write a DSL
to easily collect the input data.

**Next step:** [Defining The Input DSL](05-Defining-The-Input-Dsl)
