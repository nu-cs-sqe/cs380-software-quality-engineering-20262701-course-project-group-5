# Class YearOfPlenty
Classpath: catan.game_table.domain.development.YearOfPlentyCard

## `public class YearOfPlentyCard`

Helper class to help deal with development card logic, inherits `Development`

### `public getResources(cards : List<ResourceStack>, bank: Bank, inventory: PlayerInventory)`: void

Fetches specified resources from the bank and puts them in the given inventory. Reraises bank exception if the bank does not have enough resources. 
Sets `isFinished` to true

### `public beginEffect()`: void

Uses `DevelopmentHelper` implementation (does nothing)

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public getType()`: DevelopmentType

Returns the card development type

### Boundary Value Analysis