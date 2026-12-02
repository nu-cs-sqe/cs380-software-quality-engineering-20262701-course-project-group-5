# Class KnightCard
Classpath: catan.game_table.domain.development.KnightCard

## `public class KnightCard`

Helper class to help deal with development card logic, inherits `Development`


### `public beginEffect()`: void

Called by `DevelopmentHelper` to begin the effect, Triggers robber logic, defers to `RobberyHelper`. Sets `isFinished` to true

### `public getType()`: DevelopmentType

Returns `DevelopmentType.KNIGHT`

## Boundary Value Analysis

### Test: `public beginEffect()`: void

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| nothing | mock call to `RobberHelper`, internal isFinished  |


**Step 2: Data types**
| Variable | Type |
|---|---|
| internal isFinished | boolean|

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| no inputs | no inputs |


**Step 4: Each choice**

|              | Inputs                                                                                        | Expected output                                                                 | Implemented?       |
|--------------|-----------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|--------------------|
| Test Case 1| no inputs | mock call to `RobberyHelper`, isFinished = True | :x: |