# Client and Account Management System (Java)

A console-based Java application that models individual and institutional clients along with their associated accounts using object-oriented inheritance and bidirectional references.

## Tech Stack
- Java (OpenJDK 21)
- Apache NetBeans

## Files
- `kimproject2/KimClient.java`: Base class storing shared client attributes (client ID, address, email) and an array of associated accounts.
- `kimproject2/KimIndividualClient.java`: Subclass extending `KimClient` for individual clients (first and last name).
- `kimproject2/KimInstitutionalClient.java`: Subclass extending `KimClient` for institutional clients (contact person name).
- `kimproject2/KimAccount.java`: Represents an account linked back to its owning `KimClient` reference.
- `kimproject2/KimTest.java`: CLI entry point that collects input for two clients and four accounts, links the objects, and outputs formatted summaries.

## How to Run

Compile and run from the repository root directory:

```bash
javac kimproject2/*.java
java kimproject2.KimTest
