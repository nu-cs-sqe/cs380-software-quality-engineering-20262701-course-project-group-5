# Class DevelopmentHelper
Classpath: catan.game_table.domain.development.DevelopmentHelper

## `public class DevelopmentHelper`

Helper class to help deal with development card logic

### `public DevelopmentHelper(players: Map<Color, GamePlayer>)`

Constructor, takes in player players to edit later

### `public canPlayCards(player: Color, turnState: turnState, amount: int)`: boolean

Returns whether a number of cards can be played this turn. By default it only allows one card at a time, and only on turnState `ACTION` or `ROLL`

### `public removeCardFromInventory(player: Color, card: DevelopmentType)`: void

Removes a card from the player inventory after it is played. Only to be called after the event of each card is successfully completed

## Boundary-Value Analysis

### Method under test: `public canPlayCards(player: Color, turnState: turnState, amount: int): boolean`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
|player, turn state, amount| result |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| turnstate | turnstate enum|
| amount | integer |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue |
| turnstate | action, roll, production |
| amount |0, 1, 2|

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | player: blue, turnstate: action, amount 1 | true | :white_check_mark: |
| Test Case 2  | player: blue, turnstate: roll, amount 1 | true | :white_check_mark: |
| Test Case 3  | player: blue, turnstate: production, amount 1 | false | :white_check_mark: |
| Test Case 4  | player: blue, turnstate: action, amount 0 | false | :white_check_mark: |
| Test Case 5  | player: blue, turnstate: action, amount 2 | false | :white_check_mark: |


### Method under test: `removeCardFromInventory(player: Color, card: DevelopmentType): void`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, development type, internal game player map | call to `GamePlayer#removeDevelopment` |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| development type | development type enum |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue |
| development type | Monopoly, Year of Plenty, Victory Points |

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | player: blue, development card: monopoly | call to `GamePlayer#removeDevelopment` on the blue game player | :white_check_mark: |
| Test Case 2  | player: blue, development card: year of plenty | call to `GamePlayer#removeDevelopment` on the blue game player | :white_check_mark: |
| Test Case 3  | player: blue, development card: victory points | call to `GamePlayer#removeDevelopment` on the blue game player | :white_check_mark: |
