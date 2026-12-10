# Class YearOfPlentyHelper
Classpath: catan.game_table.domain.development.YearOfPlentyHelper

## `public class YearOfPlentyHelper`

Helper class to help deal with development card logic. Inherits from `DevelopmentHelper`

### `public validateYearOfPlentyRequest(resources: List<ResourceStack>, bank: Bank)`: boolean

Checks whether the amount of resources specified add up to required amount for Year Of Plenty, and whether the bank can fullfil that request

### `public performYearOfPlenty(player: Color, bank: Bank, resources: List<ResourceStack>)`: void

Gets two of the specified resources from the bank and puts them in the player's inventory.


## Boundary-Value Analysis


### Method under test: `validateYearOfPlentyRequest(resources: List<ResourceStack>, bank: Bank): boolean`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| resources, bank | result, call to `Bank#hasResources` |


**Step 2: Data types**
| Variable | Type |
|---|---|
| resources | list of resource stack |
| bank | Bank |
| result | boolean |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| resources | list that adds up to 1, list with 2 stacks of same resource, list with 1 of two different resources, list that adds up to 3|
| bank | bank with enough stuff, bank without enough stuff |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | resources: {ore:2}, bank: has enough | true, call to `Bank#hasResources` | :white_check_mark: |
| Test Case 2  | resources: {ore:1, brick 1}, bank: has enough | true, call to `Bank#hasResources` | :white_check_mark: |
| Test Case 3  | resources: {ore:2}, bank: does not have enough | false, call to `Bank#hasResources` | :white_check_mark: |
| Test Case 4  | resources: {ore:1}, bank: has enough | false, call to `Bank#hasResources` | :white_check_mark: |
| Test Case 5  | resources: {ore:2, lumber 1}, bank: has enough | false, call to `Bank#hasResources` | :white_check_mark: |



### Method under test: `performYearOfPlenty(player: Color, resources: List<ResourceStack>, bank: Bank): void`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player resources, bank | call to `Bank#hasResources`, call to `GamePlayer#addResources` |


**Step 2: Data types**
| Variable | Type |
|---|---|
| resources | list of resource stack |
| bank | Bank |
| player | color enum |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue |
| resources | list that adds up to 1, list with 2 stacks of same resource, list with 1 of two different resources, list that adds up to 3|
| bank | bank with enough stuff, bank without enough stuff |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | player: blue, resources: {ore:2}, bank: has enough | call to `GamePlayer#addResources`, call to `Bank#removeResources` | :white_check_mark: |
| Test Case 2  | player: blue, resources: {ore:1, brick 1}, bank: has enough | call to `GamePlayer#addResources`, call to `Bank#removeResources` | :white_check_mark: |
| Test Case 3  | player: blue, resources: {ore:2}, bank: does not have enough | `NotEnoughInventoryException` | :white_check_mark: |
| Test Case 4  | player: blue, resources: {ore:1}, bank: has enough | `NotEnoughInventoryException` | :white_check_mark: |
| Test Case 5  | player: blue, resources: {ore:2, lumber 1}, bank: has enough | `NotEnoughInventoryException` | :white_check_mark: |