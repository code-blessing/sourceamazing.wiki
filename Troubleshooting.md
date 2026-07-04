# Troubleshooting

Common errors and how to fix them.

## Schema Errors

| Error | Cause | Fix |
|---|---|---|
| `ROOT_CLASS_MUST_BE_INSTANTIATABLE` | Root class is abstract, an enum, an annotation, or an object | Use a `data class` or `interface` as root |
| `TYPE_TO_CLASS_DECONSTRUCTION_TYPE_IS_WRONG_COLLECTION_CLASS` | Used `MutableList`, `SortedSet`, `LinkedList`, etc. | Use only `List` or `Set` |
| `TYPE_TO_CLASS_DECONSTRUCTION_TYPE_NULLABLE_COLLECTION_NOT_ALLOWED` | Collection element type is nullable (`List<String?>`) | Make elements non-nullable (`List<String>`) |
| `CLASS_CANNOT_HAVE_GENERIC_TYPE_PARAMETER` | Schema class has generic type parameters | Remove type parameters from schema classes |
| `INTERFACE_CANNOT_HAVE_MEMBER_FUNCTIONS` | Schema interface declares non-property functions | Remove functions; only `val` properties are allowed |
| `ADDITIONAL_CLAZZS_ANNOTATION_LIST_EMPTY` | `@AdditionallyKnownClasses(classes = [])` with empty array | Add at least one class, or remove the annotation |

## Data Collection Errors

| Error | Cause | Fix |
|---|---|---|
| `WRONG_CLAZZ_PROPERTY_TYPE` | Used `addClazzPropertyValue` on a reference property (or vice versa) | Use `addClazzPropertyReference` for reference properties, `addClazzPropertyValue` for value properties |
| `WRONG_CLAZZ_PROPERTY_ENUM_TYPE` | Passed wrong enum type to a property | Ensure the enum type matches the property's declared enum type exactly |
| `WRONG_REFERENCED_CLAZZ_CLAZZ_PROPERTY_VALUE` | Added a model of incompatible type to a reference property | Ensure the referenced model's class matches or is a subtype of the property's declared type |
| `UNKNOWN_CLAZZ_PROPERTY` | Property name string doesn't match any property | Check spelling; property names must match the Kotlin property names exactly |
| `DUPLICATE_CLAZZ_IDENTIFIER` | Two models created with the same custom ID | Use unique IDs for each model instance |
| `UNRESOLVABLE_CIRCULAR_DEPENDENCY_DETECTED` | Circular references between data classes | Change the involved classes to interfaces (interfaces support circular references) |
| `MINIMUM_CARDINALITY_ERROR` | A required (non-nullable) property was never set | Set a value for all required properties before the schema context closes |

## Builder Errors

| Error | Cause | Fix |
|---|---|---|
| `ALIAS_IS_ALREADY_USED` | Duplicate alias name in `@NewClazzModel` annotations on the same method | Use unique alias names within each method |
| `UNKNOWN_ALIAS` | Referencing an alias not declared via `@NewClazzModel` or `@ExpectedClazzModelFromSuperiorBuilder` | Declare the alias or fix the alias name |
| `MISSING_BUILDER_ANNOTATION` | Builder interface lacks `@Builder` annotation | Add `@Builder` to the interface |
| `CLASS_MUST_BE_AN_INTERFACE` | Builder is a class instead of an interface | Change to `interface` |
| `UNKNOWN_CLAZZ_PROPERTY` | `clazzProperty` in annotation doesn't match any schema property | Check property name spelling |
| `DUPLICATE_ALIAS_IN_EXPECTED_ALIAS_FROM_SUPERIOR_BUILDER_ANNOTATION` | Same alias declared twice in `@ExpectedClazzModelFromSuperiorBuilder` | Remove the duplicate |
| `UNKNOWN_REDECLARATION_ALIAS` | `@RedeclareAliasForNestedBuilder` references a non-existent alias | Fix the alias name to match an existing one |

## Common Mistakes

1. **Using `addClazzPropertyValue` for references** — If a property's type is another schema class, you must use `addClazzPropertyReference`.

2. **Nullable collection elements** — `List<String?>` is not supported. Use `List<String>` instead.

3. **Circular data class references** — Data classes are eagerly instantiated and cannot form cycles. Switch to interfaces.

4. **Forgetting `@BuilderMethod`** — Every abstract method in a builder interface needs `@BuilderMethod`.

5. **Missing `@AdditionallyKnownClasses`** — If subtypes aren't directly discoverable from the root class hierarchy, annotate the root with `@AdditionallyKnownClasses`.

6. **Wrong enum type** — Even if two enums have identical constant names, they are incompatible. The enum type must match exactly.
