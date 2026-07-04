package org.codeblessing.sourceamazing.example.templates

import org.codeblessing.sourceamazing.example.schema.EmployeePhonebook

object PhonebookTemplate {

    fun createPhonebookOutput(phonebook: EmployeePhonebook): String {
        val sb = StringBuilder()
        sb.append("=================================\n")
        sb.append("     EMPLOYEE PHONEBOOK\n")
        sb.append("=================================\n")
        sb.append("\n")
        phonebook.employees.forEach { employee ->
            sb.append("Employee: ${employee.employeeName}\n")
            sb.append("---------------------------------\n")
            employee.phoneNumbers.forEach { phone ->
                sb.append("  ${phone.phoneType}: ${phone.phoneNumber}\n")
            }
            sb.append("\n")
        }
        sb.append("=================================\n")
        return sb.toString()
    }
}
