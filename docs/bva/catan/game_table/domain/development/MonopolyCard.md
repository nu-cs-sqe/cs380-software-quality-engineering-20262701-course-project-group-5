# Class MonopolyCard
Classpath: catan.game_table.domain.development.MonopolyCard

## `public class Monopoly card`

Helper class to help deal with development card logic, inherits `Development`

### `public monopolize(type : Class<? extends ResourceStack>, actor: Color, playerInventories : Map<Color, PlayerInventory>)`: void

Gets all of the resources of the specified type from every player, and puts them in the hand of the player who played
this card. Sets `isFinished` to true

### `public beginEffect()`: void

Uses `DevelopmentHelper` implementation (does nothing)

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be played, for a monopoly, it can be during an action turn state

### `public getType()`: DevelopmentType

Returns `DevelopmentType.MONOPOLY`

## Boundary Value Analysis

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

### Test: `public monopolize(type : Class<? extends ResourceStack>, actor: Color, playerInventories : Map<Color, PlayerInventory>)`: void

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| type, actor, player inventories | mutate player inventories, internal isFinished  |


**Step 2: Data types**
| Variable | Type |
|---|---|
| type | class type |
| actor | color enum |
| player inventories | map of int to player inventory|
| internal isFinished | boolean |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| type | {Brick, Ore, Lumber, Wool, Grain, raw}ResourceStack |
| actor | blue, none |
| player inventories | lets say 4 players total. all inventories empty, all inventories have 1 of the corresponding type, all inventories have 1 of another type, all inventories have 1 of the corresponding type and 1 o another|


**Step 4: Each choice**

|              | Inputs                                                                                        | Expected output                                                                 | Implemented?       |
|--------------|-----------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|--------------------|
| Test Case 1 | actor: none  | `Exception(playere cannot be none)` | :x: |
| Test Case 2 | actor: blue, type: brick, player inventories: all empty  | inventories remain empty, isFinished = true | :x: |
| Test Case 3 | actor: blue, type: ore, player inventories: all have 1 ore  | inventories<Blue: 4 ore, everyone else: empty>, isFinished = true | :x: |
| Test Case 3 | actor: blue, type: grain, player inventories: all have 1 wool  | inventories: all have one wool, isFinished = true | :x: |
| Test Case 3 | actor: blue, type: lumber, player inventories: all have 1 wool, 1 lumber  | inventories<Blue: 4 lumber, 1 wool, everyone else: 1 wool>, isFinished = true | :x: |
