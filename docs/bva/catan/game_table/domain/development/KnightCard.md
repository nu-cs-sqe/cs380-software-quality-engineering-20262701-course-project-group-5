# Class KnightCard
Classpath: catan.game_table.domain.development.KnightCard

## `public class KnightCard`

Helper class to help deal with development card logic, inherits `Development`


### `public beginEffect()`: void

Called by `DevelopmentHelper` to begin the effect, Triggers robber logic, defers to `RobberyHelper`. Sets `isFinished` to true

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public getType()`: DevelopmentType

Returns the card development type

## Boundary Value Analysis