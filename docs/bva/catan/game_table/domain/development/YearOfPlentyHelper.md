# Class YearOfPlentyHelper
Classpath: catan.game_table.domain.development.YearOfPlentyHelper

## `public class YearOfPlentyHelper`

Helper class to help deal with development card logic. Inherits from `DevelopmentHelper`

### `public validateYearOfPlentyRequest(resources: List<ResourceStack>, bank: Bank)`: boolean

Checks whether the amount of resources specified add up to required amount for Year Of Plenty, and whether the bank can fullfil that request

### `public performYearOfPlenty(player: Color, bank: Bank, resources: List<ResourceStack>)`: void

Gets two of the specified resources from the bank and puts them in the player's inventory.


## Boundary-Value Analysis