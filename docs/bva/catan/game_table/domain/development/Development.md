# Abstract class Development
Classpath: catan.game_table.domain.development.Development

### `public Development()`

Consturcotr, sets `isFinished` to false

### `public abstract beginEffect()`: void

Called by `DevelopmentHelper` to begin the effect, does nothing by default

### `public abstract canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public isEffectFinished()`: boolean

Getter, returns whether the effect is finished or not

### `public abstract getType()`: DevelopmentType

Returns the card development type

## Boundary-Value Analysis

all of these are abstract so they should be tested by the inheritors