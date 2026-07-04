package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.schema.EmployeePhonebook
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
