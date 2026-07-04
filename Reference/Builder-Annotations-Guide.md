# Builder Annotations Guide

Builders are Kotlin interfaces annotated with SourceAmazing annotations.
SourceAmazing creates dynamic proxy implementations at runtime — you never
implement the interface yourself.

For a hands-on introduction, see
[Defining The Input DSL](../Step-By-Step-Example/05-Defining-The-Input-Dsl).

## Annotation Reference

### Interface-Level Annotations

| Annotation | Purpose |
|---|---|
| `@Builder` | Marks an interface as a builder. Required. |
| `@ExpectedClazzModelFromSuperiorBuilder(clazz, alias)` | Declares that this builder expects an existing model (identified by alias) from the parent builder. Repeatable. |

### Method-Level Annotations

| Annotation | Purpose                                                                                                                                     |
|---|---------------------------------------------------------------------------------------------------------------------------------------------|
| `@BuilderMethod` | Marks an abstract method for dynamic implementation. Required on each method.                                                               |
| `@NewClazzModel(clazz, alias)` | Creates a new model instance each time the method is called. Repeatable.                                                                    |
| `@SetClazzModelOfAlias(alias, clazzProperty, referencedAlias)` | Adds the model identified by `referencedAlias` to a reference property of the model identified by `alias`. You can link instances together. |
| `@SetFixedStringValue(alias, clazzProperty, value)` | Sets a fixed string value on a property every time the method is called.                                                                    |
| `@SetFixedIntValue(alias, clazzProperty, value)` | Sets a fixed int value on a property every time the method is called.                                                                       |
| `@SetFixedBooleanValue(alias, clazzProperty, value)` | Sets a fixed boolean value on a property every time the method is called.                                                                   |
| `@SetFixedEnumValue(alias, clazzProperty, value)` | Sets a fixed enum value on a property every time the method is called. The `value` is the enum constant name as a string.                   |
| `@RedeclareAliasForNestedBuilder(alias, newAlias)` | Renames an alias before passing it to a nested builder. This is helpful when reusing the same interface for a nested entity.                |

### Parameter-Level Annotations

| Annotation | Purpose |
|---|---|
| `@SetAsValue(alias, clazzProperty)` | Assigns the parameter value to a property of the model identified by `alias`. |
| `@SetClazzModelOfId(alias, clazzProperty)` | Links a model (found by the passed-in ID) to a reference property. |
| `@SetAsClazzModelId(alias)` | Sets the unique model ID from the parameter value. |
| `@InjectBuilder` | Injects a nested builder implementation. Must be the last parameter. |
| `@IgnoreNullValue` | Silently ignores null values instead of throwing. Use with nullable parameters. |

### ClazzPropertyModification

Both `@SetAsValue` and `@SetClazzModelOfId` accept a `modification` parameter:
- `ClazzPropertyModification.ADD` (default) — appends the value without removing existing values
- `ClazzPropertyModification.REPLACE` — clears existing values and replaces with the new one

## The Alias System

Aliases are named references to model instances within a builder scope.

**Creating aliases:**
- `@NewClazzModel(clazz = MyClass::class, alias = "myAlias")` — creates a new model and names it
- `@ExpectedClazzModelFromSuperiorBuilder(clazz = MyClass::class, alias = "myAlias")` — imports a model from the parent builder

**Using aliases:**
- `@SetAsValue(alias = "myAlias", ...)` — set a value on the named model
- `@SetClazzModelOfAlias(alias = "owner", referencedAlias = "child")` — link two models

**Rules:**
- Alias names must be unique within a method's annotation scope
- Nested builders can only use aliases they explicitly declare via `@ExpectedClazzModelFromSuperiorBuilder`
- A root builder's `@ExpectedClazzModelFromSuperiorBuilder` with the default alias `"root"` automatically receives the schema root model

**Renaming aliases for nested builders:**

Use `@RedeclareAliasForNestedBuilder` when a nested builder expects
a different alias name than the one used in the parent:

```kotlin
@BuilderMethod
@RedeclareAliasForNestedBuilder(alias = "employee", newAlias = "parentEmployee")
fun details(@InjectBuilder builder: DetailsDsl.() -> Unit): MyBuilder
```

## DSL Style vs Builder Style

**DSL style** — the last parameter is an `@InjectBuilder` lambda:
```kotlin
@BuilderMethod
@NewClazzModel(clazz = Employee::class, alias = "emp")
fun employee(
    @SetAsValue(alias = "emp", clazzProperty = "name") name: String,
    @InjectBuilder builder: EmployeeDsl.() -> Unit,
): PhonebookDsl
```
Usage: `dsl.employee("John") { phoneNumber(...) }`

**Builder style** — the return type is the nested builder:
```kotlin
@BuilderMethod
@NewClazzModel(clazz = Employee::class, alias = "emp")
fun employee(
    @SetAsValue(alias = "emp", clazzProperty = "name") name: String,
): EmployeeDsl
```
Usage: `dsl.employee("John").phoneNumber(...)`

Both patterns are valid and can be mixed within the same builder.

## Vararg Parameters

Builder method parameters can be `vararg` to accept multiple values:

```kotlin
@BuilderMethod
fun addTags(
    @SetAsValue(alias = "item", clazzProperty = "tags") vararg tags: String,
): MyBuilder
```

Each element is appended to the property (using `ADD` modification by default).
