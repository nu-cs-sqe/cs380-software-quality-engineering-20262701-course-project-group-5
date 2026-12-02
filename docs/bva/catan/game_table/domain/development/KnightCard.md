# Class KnightCard
Classpath: catan.game_table.domain.development.KnightCard

## `public class KnightCard`

Helper class to help deal with development card logic, inherits `Development`

### `public moveRobber()`: void

Triggers robber logic, defers to `RobberyHelper`

### `package private finishEffect()`: void

Called by `DevelopmentHelper` to signal that this card is done

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public getType()`: DevelopmentType

Returns the card development type

## Boundary Value Analysis