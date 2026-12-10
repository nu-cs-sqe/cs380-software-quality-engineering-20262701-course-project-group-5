# Class VictoryPointHelper
Classpath: catan.game_table.domain.development.VictoryPOintHelper

## `public class VictoryPointHelper`

Helper class to help deal with development card logic. Inherits from `DevelopmentHelper`

### `public canPlayCards(player: Color, turnState: turnState, amount: int)`: boolean

Overrides `DevelopmentHelper#canPlayCard`. Checks whether the player's victory point totals + `AMOUNT` is greater than or equal to the victory threshold

### `public playVP(player: Color, turnState: turnState, amount: int)`: void

Adds victory points to player, throws an exception if `canPlayCards` would return false, otherwise queues up a `WinEvent`

## Boundary-Value Analysis

### Method under test: `public canPlayCards(player: Color, turnState: turnState, amount: int): boolean`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, turn state, amount, game player states | calls to `GameSession#insertFollowupEvents` and `GamePlayer#addVictoryPoints` |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| turn state | turn state enum |
| amount | integer |
| game players | map of color -> gameplayer|

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue |
| turnstate | roll, action, production |
| game player states | player has 8 or 9 points |
| amount | from (10 - playerPoints) {+0, +1, -1} (as going over still wins)  |

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | player: blue, turn state: action, amount 1, game player states: blue has 9 VPs | true | :white_check_mark: |
| Test Case 2  | player: blue, turn state: action, amount 1, game player states: blue has 8 VPs | false | :white_check_mark: |
| Test Case 3  | player: blue, turn state: roll, amount 2, game player states: blue has 8 VPs | true | :white_check_mark: |
| Test Case 4  | player: blue, turn state: action: amount 2, game player states: blue has 9 VPs | true | :white_check_mark: |
| Test Case 5  | player: blue, turn state: action: amount 0, game player states: blue has 9 VPs | false | :white_check_mark: |

### Method under test: `public playVP(player: Color, turnState: turnState, amount: int): void`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, turn state, amount, game player states | result |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| turn state | turn state enum |
| amount | integer |
| game players | map of color -> gameplayer|

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue |
| turnstate | roll, action, production |
| game player states | player has 8 or 9 points |
| amount | from (10 - playerPoints) {+0, +1, -1} (as going over still wins)  |

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | player: blue, turn state: action, amount 1, game player states: blue has 9 VPs | call to `GamePlayer#addVictoryPoints`, call to `GameSession#insertFollowupEvents` | :x: |
| Test Case 2  | player: blue, turn state: action, amount 1, game player states: blue has 8 VPs | `RuntimeException(this cant win)` | :x: |
| Test Case 3  | player: blue, turn state: roll, amount 2, game player states: blue has 8 VPs | call to `GamePlayer#addVictoryPoints`, call to `GameSession#insertFollowupEvents` | :x: |
| Test Case 4  | player: blue, turn state: action: amount 2, game player states: blue has 9 VPs | call to `GamePlayer#addVictoryPoints`, call to `GameSession#insertFollowupEvents` | :x: |
| Test Case 5  | player: blue, turn state: action: amount 0, game player states: blue has 9 VPs | `RuntimeException(this cant win)` | :x: |