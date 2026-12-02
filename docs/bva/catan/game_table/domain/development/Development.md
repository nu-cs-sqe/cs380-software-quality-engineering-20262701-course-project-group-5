# Abstract class Development
Classpath: catan.game_table.domain.development.Development

### `package private finishEffect()`: void

Called by `DevelopmentHelper` to signal that this card is done

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public getType()`: DevelopmentType

Returns the card development type

## Boundary-Value Analysis

all of these are abstract so they should be tested by the inheritors