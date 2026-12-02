# Class YearOfPlenty
Classpath: catan.game_table.domain.development.YearOfPlentyCard

## `public class YearOfPlentyCard`

Helper class to help deal with development card logic, inherits `Development`

### `public getResources(color: actor, cards : List<ResourceStack>, bank: Bank)`: void

Fetches specified resources from the bank and puts them in the given inventory. Reraises bank exception if the bank does not have enough resources. 
Sets `isFinished` to true. Uses BankTradeHelper with a free trade

### `public beginEffect()`: void

Uses `DevelopmentHelper` implementation (does nothing)

### `public getType()`: DevelopmentType

Returns `DevelopmentType.YEAR_OF_PLENTY`

### Boundary Value Analysis

### Test: `public getResources(color: actor, cards : List<ResourceStack>, bank: Bank)`: void

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| cards, bank, player inventory | player inventory and bank mutation |

**Step 2: Data types**
| Variable | Type |
|---|---|
| cards | list of resource stack |
| bank | bank |
| player inventory | PlayerInventory |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| actor | blue | 
| cards | sum of resources is {1, 2, 3} (correct is 2), do 2 of same and 1 of two different things for good measure |
| bank | has enough resources, does not have resources|


**Step 4: Each choice**

|              | Inputs                                                                                        | Expected output                                                                 | Implemented?       |
|--------------|-----------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|--------------------|
| Test Case 1 | cards <1 ore> | `Exception(year of plenty gets two resources)` | :x: |
| Test Case 2 | cards <1 ore, 2 lumber> | `Exception(year of plenty gets two resources)` | :x: |
| Test Case 3 | cards <2 lumber> | mock call to `BankTradeHelper` | :x: |
| Test Case 3 | cards <1 lumber, 1 ore> | mock call to `BankTradeHelper` | :x: |