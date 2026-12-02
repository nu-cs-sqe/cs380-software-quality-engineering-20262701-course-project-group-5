# Abstract class Development
Classpath: catan.game_table.domain.development.Development

### `public Development()`

Constructor, sets `isFinished` to false

### `public abstract beginEffect()`: void

Called by `DevelopmentHelper` to begin the effect, does nothing by default

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be played during this turn phase. Default is only during action turn

### `public isEffectFinished()`: boolean

Getter, returns whether the effect is finished or not

### `public abstract getType()`: DevelopmentType

Returns the card development type

## Boundary-Value Analysis


### Test: `public canBePlayed(turnState: TurnState)`: boolean

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| turn state | true/false  |


**Step 2: Data types**
| Variable | Type |
|---|---|
| turn state | turn state enum |
| output | boolean |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| turn state | action, roll ( or other)|


**Step 4: Each choice**

|              | Inputs                                                                                        | Expected output                                                                 | Implemented?       |
|--------------|-----------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|--------------------|
| Test Case 1 | turn state: action  | true | :x: |
| Test Case 2 | turn state: roll  | false | :x: |