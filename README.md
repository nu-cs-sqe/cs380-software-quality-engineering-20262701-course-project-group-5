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
- JDK 21
- JUnit 5.10
- Gradle 8.10

## Code Standards

Checkstyle runs on production and test Java sources. A violation fails the Gradle build.

| Rule                            | Limit                                            | Notes                                                                       |
|---------------------------------|--------------------------------------------------|-----------------------------------------------------------------------------|
| Line length                     | 150 characters                                   | Package and import declarations, links, and URLs are exempt.                |
| Parameters                      | 4 per method, 5 per constructor                  | Group related parameters when appropriate.                                  |
| Top-level types                 | 1 per file                                       | Nested types are allowed.                                                   |
| Empty catch blocks              | Disallowed                                       | A comment or an exception variable named `expected` or `ignore` is allowed. |
| Unused and redundant imports    | Disallowed                                       |                                                                             |
| `equals()` and `hashCode()`     | Override `hashCode()` when overriding `equals()` |                                                                             |
| Boolean expressions and returns | Simplify redundant logic                         |                                                                             |

## Exceptions

### Scope Reduction

The following features will be skipped, for the purpose of reducing project scope:

- Robber feature
- Knight development card (and therefore largest army award)
- Road Builder development card
- GUI

### Code Coverage
- Updated BVA and tests to ensure that ResourceStack.hashCode() generates different hash codes when used with two instances of ResourceStack which would not be considered equal, in addition to testing the case where the hash codes are the same. This allows the full method to be justified under TDD, whereas before it could have simply always returned the same code, and all test cases where the hash codes must be the same would have passed.
- Added test cases for every child of ResourceStack to test their overrides of makeNewStackOfSameType, to justify actually creating those overrides under TDD. Previous production code did not qualify as "bare minimum", so code coverage left gaps. In this instance, test cases were documented and added after production code was written to resolve these gaps, we will be careful to avoid such violations going forward.
- `PieceData`: `equals()` requires null checks but our functions should not take null inputs so the branch is never covered.
- 11/21: The current tests do not exercise `getLocationType()` on `Vertex`, `Edge`, or `Hex`, or the enum's display labels. Placement validation has yet to use this API.
- 11/24: getHarborsFor() in GameBoard not yet exercised
### Mutation Testing
- `PieceData`: `hashCode()` adds hash of PieceData's fields and an equivalent mutant where the fields are subtracted will not be killed.
- 11/21: PIT reports four uncovered mutants for the location-type API, one in each of the three `getLocationType()` implementations and one in `LocationType.toString()`.
### TDD Violations
- Some early commits made in developing the PlacementHelper class were corrupted and don't reflect development of
  passing test cases due to incorrectly rebasing. Additionally, some mid-development refactors involved tests being
  rewritten potentially not following strict TDD workflow.
### Others
Note: the Resource package should be integration tested with the bank and player packages

Note: Documentation and BVA for createNeighbors() in GameBoard.md was accidentally deleted on commit 27a59bc and restored on commit 50819d6. No relevant test nor production code was altered in this process. 
## Spotbugs
URF_UNREAD_FIELD — "Field is written but never read"

Files:
src/main/java/catan/game_table/domain/piece/City.java (class-level)
Why: The City class has a ScoreTracker field of the player that owns it. The City class initializes the field so that when placed on the board, the PlacementHelper can trigger an update to the owning players points. Because the write and the read are in different methods, SpotBugs treats the field as written but never read.
src/main/java/catan/game_table/domain/piece/Settlement.java (class-level)
Why: The Settlement class has a ScoreTracker field of the player that owns it. The Settlement class initializes the field so that when placed on the board, the PlacementHelper can trigger an update to the owning players points. Because the write and the read are in different methods, SpotBugs treats the field as written but never read.

EI_EXPOSE_REP2 — Stores a reference to an externally mutable object

The filter applies to the `board` and `bank` assignments in the `BankTradeHelper` constructor. The helper shares the live `GameBoard` so harbor access reflects current placements, and it shares the live `Bank` so trades update the game's resource supply. 
Files: [BankTradeHelper.java](src/main/java/catan/game_table/domain/trade/BankTradeHelper.java) · [SpotBugs filter](config/spotbugs/exclude.xml)
Making the `board` and `bank` fields public in `BankTradeHelper` would fix this bug, but that would break encapsulation guidelines in Clean Code because callers could directly access the live board and bank.
It also applies to src/main/java/catan/game_Table/domain/player/GamePlayer.java
The player stores an externally created inventory for dependency injection reasons

EI_EXPOSE_REP - Exposed internal representation by returning reference to mutable object
File:
catan/game_table/domain/player/GamePlayer.java (class-level)
Why: PlayerInventory is accessed so copies of its can be printed out. The object cannot be copied so it must be directly passed back, although its fields are never modified, only the inventory is accessed to get copies of relevant data.

File:
catan/game_table/domain/GameTableHolder.java (class-level)
Why: Copies of internals cannot be directly obtained to protect from mutability so object is returned in whole. Nothing is modified when accessed. 


### Testing

Integration testing in Trade package:

- Proposal and counteroffer tests use real `ResourceStack` objects to exercise resource-type and quantity validation.
- Offer lifecycle tests use real `TradeOffer` objects to verify that identical terms can belong to distinct offers and that acceptance updates only the selected offer.


### Unfinished items

some of these were not finished in time, and were merged in the interest of having something to show for the project

Including:
- GameSession
- Development controller / view