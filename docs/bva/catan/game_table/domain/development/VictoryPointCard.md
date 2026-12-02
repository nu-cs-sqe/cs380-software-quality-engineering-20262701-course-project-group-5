# Class VictoryPointCard
Classpath: catan.game_table.domain.development.VictoryPointCard

## `public class VictoryPointCard`

Helper class to help deal with development card logic, inherits `Development`


### `public beginEffect()`: void

Sets `isFinished` to true

### `public getType()`: DevelopmentType

Returns `DevelopmentType.VICTORY_POINT`

## Boundary Value Analysis

### Test: `public beginEffect()`: void

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| internal is finisheed | internal isFinished |


**Step 2: Data types**
| Variable | Type |
| internal isFinished | boolean |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| isFinished | true, false |


**Step 4: Each choice**

|              | Inputs                                                                                        | Expected output                                                                 | Implemented?       |
|--------------|-----------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|--------------------|
| Test Case 1 | isFinished = false | isFinished = true | :x: |
| Test Case 2 | isFinished = true | isFinished = true | :x: |