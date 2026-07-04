# Schema Guide

This guide covers all schema features. For a hands-on introduction,
see the [Step-By-Step Example](../Step-By-Step-Example/01-The-Example-Project).

## Property Types & Cardinality

SourceAmazing determines property cardinality from the Kotlin type:

| Kotlin Type | Cardinality | Default |
|---|---|---|
| `val x: String` | Exactly one (required) | Must be set |
| `val x: String?` | Zero or one (optional) | `null` |
| `val x: List<T>` | Zero to many (ordered) | Empty list |
| `val x: Set<T>` | Zero to many (unique) | Empty set |

**Supported value types:** `String`, `Int`, `Long`, `Boolean`, and enum classes.

**Collection rules:**
- Only `List` and `Set` are supported. `MutableList`, `SortedSet`, etc. will cause a `TYPE_TO_CLASS_DECONSTRUCTION_TYPE_IS_WRONG_COLLECTION_CLASS` error.
- Collection element types must be non-nullable. `List<String?>` is invalid.

## Value Properties vs Reference Properties

A property whose type is another class or interface in your schema is a
**reference property**. All other types (String, Int, Boolean, enums) are
**value properties**.

```kotlin
data class Employee(
    val employeeName: String,    // value property
    val phoneNumber: PhoneNumber // reference property
)
```

When using the [Data Collection API](Data-Collection-API-Guide), this distinction
matters: use `addClazzPropertyValue` for values and `addClazzPropertyReference`
for references. Mixing them up throws `WRONG_CLAZZ_PROPERTY_TYPE`.

## Data Class vs Interface

Both `data class` and `interface` work as schema types. You can mix them freely.

| | Data Class | Interface |
|---|---|---|
| Instantiation | Eager (created immediately) | Lazy (dynamic proxy, resolved on access) |
| Circular references | Not allowed | Allowed |
| Properties | Constructor parameters | Abstract `val` declarations |

**Key rule:** Circular references between data classes cause
`UNRESOLVABLE_CIRCULAR_DEPENDENCY_DETECTED`. If your models reference
each other cyclically, use interfaces instead.

```kotlin
// This works — interfaces support circular references
interface NodeA { val ref: NodeB }
interface NodeB { val ref: NodeA }

// This fails — data classes cannot form cycles
data class NodeA(val ref: NodeB)  // ERROR
data class NodeB(val ref: NodeA)
```

**Recommendation:** Use data classes for simple leaf types. Use interfaces
when models reference each other or when you want SourceAmazing to handle
instantiation via proxies.

## Inheritance & Sealed Interfaces

Interface inheritance hierarchies are fully supported. A property typed
as `List<BaseInterface>` can hold instances of any subtype.

```kotlin
interface Animal { val name: String }
interface Dog : Animal { val breed: String }
interface Cat : Animal { val isIndoor: Boolean }

data class Zoo(val animals: List<Animal>) // can hold Dog and Cat instances
```

Sealed interfaces work the same way.

### @AdditionallyKnownClasses

When subtypes are not directly discoverable from the root class (e.g., they
are not used as property types anywhere in the hierarchy), annotate the
root schema class:

```kotlin
@AdditionallyKnownClasses(classes = [Dog::class, Cat::class])
data class Zoo(val animals: List<Animal>)
```

Without this, SourceAmazing may not discover `Dog` and `Cat` during
schema analysis.

## UniqueId & ClazzModelId

Every model instance gets an auto-generated identity. You can also assign
custom IDs for later reference:

```kotlin
// Using the Data Collection API:
val myId = UniqueId.of("employee-john")
val john = schemaContext.dataCollector.newClazzModel(Employee::class, myId)

// Later, retrieve the same model:
val sameJohn = schemaContext.dataCollector.existingClazzModel(myId)
```

In builders, use `@SetAsClazzModelId` on a method parameter to set the
model's ID from user input. See the
[Builder Annotations Guide](Builder-Annotations-Guide) for details.
