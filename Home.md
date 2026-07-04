SourceAmazing is a Kotlin library for schema-driven data collection.
You define a data model using plain Kotlin classes, collect data into it
via a type-safe DSL or the data collection API, then use the populated
model to generate output.

## Getting Started

Follow the step-by-step tutorial to build an employee phonebook generator:

1. [The Example Project](Step-By-Step-Example/01-The-Example-Project) — Define the data model
2. [Install SourceAmazing](Step-By-Step-Example/02-Install-Sourceamazing) — Set up the Gradle project
3. [Setup The Process](Step-By-Step-Example/03-Setup-The-Process) — Wire the components
4. [Defining The Schema](Step-By-Step-Example/04-Defining-The-Schema) — Implement schema classes
5. [Defining The Input DSL](Step-By-Step-Example/05-Defining-The-Input-Dsl) — Create builder interfaces
6. [Defining The Output](Step-By-Step-Example/06-Defining-The-Output) — Generate files from collected data

## Reference Guides

- [Schema Guide](Reference/Schema-Guide) — Property types, cardinality, references, inheritance, data class vs interface
- [Builder Annotations Guide](Reference/Builder-Annotations-Guide) — All builder annotations, the alias system, DSL vs builder style
- [Data Collection API Guide](Reference/Data-Collection-API-Guide) — The low-level API for programmatic data collection
- [Troubleshooting](Reference/Troubleshooting) — Common errors and how to fix them
