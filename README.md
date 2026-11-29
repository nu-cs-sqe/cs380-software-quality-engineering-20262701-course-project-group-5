![Gradle Build](https://github.com/nu-cs-sqe/cs380-software-quality-engineering-20262701-course-project-group-5/actions/workflows/main.yml/badge.svg)

![Missed complexity](https://github.com/nu-cs-sqe/cs380-software-quality-engineering-20262701-course-project-group-5/raw/badges/complexity.svg)

![Mutants killed](https://github.com/nu-cs-sqe/cs380-software-quality-engineering-20262701-course-project-group-5/raw/badges/mutants-killed.svg)

# Settlers of Catan (by team Toyota Camry)

## Contributors
- Anthony Alvarez
- Breanna Lu
- Hayley McCormack
- Xavier Khan
- Daniel Murphy

## Dependencies
- JDK 11
- JUnit 5.10
- Gradle 8.10

## Code Standards

Checkstyle runs on production and test Java sources. A violation fails the Gradle build.

| Rule | Limit | Notes |
| --- | --- | --- |
| Line length | 150 characters | Package and import declarations, links, and URLs are exempt. |
| Parameters | 3 per method, 5 per constructor | Group related parameters when appropriate. |
| Top-level types | 1 per file | Nested types are allowed. |
| Empty catch blocks | Disallowed | A comment or an exception variable named `expected` or `ignore` is allowed. |
| Unused and redundant imports | Disallowed | |
| `equals()` and `hashCode()` | Override `hashCode()` when overriding `equals()` | |
| Boolean expressions and returns | Simplify redundant logic | |

## Exceptions
### Code Coverage
- `PieceData`: `equals()` requires null checks but our functions should not take null inputs so the branch is never covered.
### Mutation Testing
- `PieceData`: `hashCode()` adds hash of PieceData's fields and an equivalent mutant where the fields are subtracted will not be killed.
### Others
N/A
