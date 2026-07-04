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
