## Using the Kotlin classes to fill the templates

Create a kotlin file like the one below.
The method receives the previously defined `EmployeePhonebook` instance
and writes a formatted phonebook as a String.

There is no magic in this method, you just access the data through
normal Kotlin properties on the classes and interfaces that we defined
in the schema.

```kotlin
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

```

## Write the output files

We already created the file `PhonebookGenerator` with the method
`generatePhonebook(phonebook: EmployeePhonebook)`.

We will now extend the method to write the phonebook output to a file.

```kotlin
package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.templates.PhonebookTemplate
import java.nio.file.Path
import java.nio.file.Paths
import kotlin.io.path.createDirectories
import kotlin.io.path.writeText

object PhonebookGenerator {
    private val outputDirectory: Path = Paths.get("output")

    fun generatePhonebook(phonebook: EmployeePhonebook) {
        outputDirectory.createDirectories()
        val content = PhonebookTemplate.createPhonebookOutput(phonebook)
        val targetFile = outputDirectory.resolve("phonebook.txt")
        targetFile.writeText(content)
        println("Phonebook written to $targetFile")
    }
}

```
The code should be easy to read. We generate the phonebook content using
the template and write it to a file in the `output` directory.

### Run the code generator

Run your code generator again using the gradle command line:
```shell
./gradlew run
```

As a result, you should have in the directory _output_ one file
_phonebook.txt_ generated with the following content:

```
=================================
     EMPLOYEE PHONEBOOK
=================================

Employee: John Smith
---------------------------------
  MOBILE: +41-123-45-67
  LANDLINE: +41-345-67-89

Employee: Maggie Smith
---------------------------------
  FAX: +1-258-987-65-43

=================================
```

Play around by adding some more employee definitions into the DSL and
extend the model with more classes and properties.

## You finished this tutorial successfully

Congratulation! Your code generation journey with more sophisticated beautiful
code has started right now.
