package org.codeblessing.sourceamazing.example

import org.codeblessing.sourceamazing.example.dsl.PhonebookDsl
import org.codeblessing.sourceamazing.example.schema.PhoneTypeEnum

object PhonebookDataCollector {

    fun collectPhonebookData(dataCollector: PhonebookDsl) {
        dataCollector
            .employee("John Smith") {
                phoneNumber(PhoneTypeEnum.MOBILE, "+41-123-45-67")
                phoneNumber(PhoneTypeEnum.LANDLINE, "+41-345-67-89")
            }
            .employee("Maggie Smith") {
                phoneNumber(PhoneTypeEnum.FAX, "+1-258-987-65-43")
            }
    }
}
