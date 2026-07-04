# Data Collection API Guide

The data collection API is the lower-level API that builders use internally.
You can also use it directly for programmatic data collection — useful when
builders are overkill or when you want full control.

## Overview

Within `SchemaApi.withSchema { schemaContext -> ... }`, access the data
collector via `schemaContext.dataCollector`.

## Core Methods

| Method | Purpose |
|---|---|
| `rootClazzModel()` | Returns the data collector for the root model instance |
| `newClazzModel(clazz)` | Creates a new model instance of the given type |
| `newClazzModel(clazz, clazzModelId)` | Creates a new model with a custom ID |
| `existingClazzModel(clazzModelId)` | Retrieves an existing model by its ID |

All methods return a `ClazzModel` instance for method chaining.

## Value Operations

Use these for value properties (String, Int, Boolean, enum):

| Method | Purpose |
|---|---|
| `addClazzPropertyValue(clazzProperty, value)` | Appends a single value |
| `addClazzPropertyValues(clazzProperty, values)` | Appends a list of values |
| `replaceWithClazzPropertyValues(clazzProperty, values)` | Clears and replaces all values |

## Reference Operations

Use these for reference properties (properties whose type is another schema class):

| Method | Purpose |
|---|---|
| `addClazzPropertyReference(clazzProperty, reference)` | Appends a single reference |
| `addClazzPropertyReferences(clazzProperty, references)` | Appends a list of references |
| `replaceWithClazzPropertyReferences(clazzProperty, references)` | Clears and replaces all references |

The `reference` parameter can be a `ClazzModel` (returned by `newClazzModel`)
or a model ID (passed to `newClazzModel(clazz, id)` earlier).

**Important:** Do not mix up value and reference methods. Using
`addClazzPropertyValue` on a reference property (or vice versa) throws
`WRONG_CLAZZ_PROPERTY_TYPE`.

## Complete Example

The same phonebook example from the tutorial, using the data collection API
directly instead of a builder:

```kotlin
val phonebook: EmployeePhonebook =
    SchemaApi.withSchema(rootClazz = EmployeePhonebook::class) { schemaContext ->
        val mobileOfJohn =
            schemaContext.dataCollector
                .newClazzModel(clazz = PhoneNumber::class)
                .addClazzPropertyValue(clazzProperty = "phoneNumber", value = "+41-123-45-67")
                .addClazzPropertyValue(clazzProperty = "phoneType", value = PhoneTypeEnum.MOBILE)

        val landlineOfJohn =
            schemaContext.dataCollector
                .newClazzModel(clazz = PhoneNumber::class)
                .addClazzPropertyValue(clazzProperty = "phoneNumber", value = "+41-345-67-89")
                .addClazzPropertyValue(clazzProperty = "phoneType", value = PhoneTypeEnum.LANDLINE)

        val john =
            schemaContext.dataCollector
                .newClazzModel(clazz = Employee::class)
                .addClazzPropertyValue(clazzProperty = "employeeName", value = "John Smith")
                .addClazzPropertyReference(clazzProperty = "phoneNumbers", references = mobileOfJohn)
                .addClazzPropertyReference(clazzProperty = "phoneNumbers", references = landlineOfJohn)

        schemaContext.dataCollector
            .rootClazzModel()
            .addClazzPropertyReference(clazzProperty = "employees", references = john)
    }
```

Note how:
- Value properties (`employeeName`, `phoneType`) use `addClazzPropertyValue`
- Reference properties (`phoneNumbers`, `employees`) use `addClazzPropertyReference`
- `rootClazzModel()` accesses the root `EmployeePhonebook` instance
- Method chaining keeps the code fluent
