Let's assume that we want to build a simple employee phonebook application
that generates a formatted text file listing all employees and their
phone numbers.
We want to generate the phonebook output automatically based on some
definitions that we maintain as a Kotlin DSL.

## The data model

In a first step we define the main data classes we need for our
employee phonebook application:

1. _EmployeePhonebook_:
The root of our data model. It contains a list of all employees.

2. _Employee_:
Each employee has a name and a list of phone numbers.

3. _PhoneNumber_:
Each phone number has a type (mobile, landline, fax) and the
actual phone number string.

After having the main classes defined, we continue to define some
additional data for each class, the _**properties**_:
* The _EmployeePhonebook_ has a list of employees (_employees_).
* Each _Employee_ has a name (_employeeName_) and a list of
phone numbers (_phoneNumbers_).
* Each _PhoneNumber_ has a type (_phoneType_) like MOBILE, LANDLINE
or FAX and the actual number string (_phoneNumber_).

This brings us to the following data model:

```mermaid
---
title: Data Model
---

erDiagram
    EmployeePhonebook ||--o{ Employee : "one phonebook contains zero to many employees"
    EmployeePhonebook {
        Employee employees
    }
    Employee ||--o{ PhoneNumber : "one employee has zero to many phone numbers"
    Employee {
        string employeeName
        PhoneNumber phoneNumbers
    }
    PhoneNumber {
        PhoneTypeEnum phoneType
        string phoneNumber
    }

```

Some keywords used in this documentation:

* The whole tree of classes is called the _**Schema**_.

* The Schema contains _**Classes**_ (or interfaces)
like _EmployeePhonebook_, _Employee_, _PhoneNumber_.

* Each Class can have multiple _**Properties**_
like _employees_, _employeeName_, _phoneNumbers_, _phoneType_, _phoneNumber_.

## The output of the code generation

To work with the given input, we need to fill it into a template text
and to write the template output to a file.

The template contains placeholders that will be filled with the
collected data.

**Next step:** [Install Sourceamazing](02-Install-Sourceamazing)
