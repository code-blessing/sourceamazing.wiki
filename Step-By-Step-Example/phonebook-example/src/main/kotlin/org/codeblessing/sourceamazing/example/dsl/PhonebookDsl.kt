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
