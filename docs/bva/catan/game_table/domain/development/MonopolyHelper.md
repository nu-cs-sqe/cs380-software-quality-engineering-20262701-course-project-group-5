# Class MonopolyHelper
Classpath: catan.game_table.domain.development.MonopolyHelper

## `public class MonopolyHelper`

Helper class to help deal with development card logic. Inherits from `DevelopmentHelper`

### `public monopolize(player: Color, type: Class<? extends ResourceStack>)`: void

Takes all the cards across each opponents' hands of a specific resource type, and adds them to the inventory of the specified player

## Boundary-Value Analysis

### Method under test: `monopolize(player: Color, type: Class<? extends ResourceStack>): void`


**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, type, internal player map | if that resource is in play calls to `GamePlayer#removeResources` and `GamePlayer#addResources` |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| type | cases of resource type |
| internal player map | color enum -> game player map |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, red |
| type | {Ore,Grain,Lumber,Wool,Brick} resource stacks |
| internal game player map | each player has 1 of the resource, each player has no resources, one player that is not the same type as the other player has 2 of the resource, each player has a different resource, lets just say map has red/blue/white/orange |

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1  | player: blue, resource: grain, internal player map: no one has resources | internal player map stays the same | :white_check_mark: |
| Test Case 2  | player: blue, resource: lumber, internal player map: each player has 1 lumber | internal player map: blue has 4 lumber, every one else 0 | :white_check_mark: |
| Test Case 3  | player: red, resource: brick, internal player map: orange has 2 brick | internal player map: red has 2 brick, every one else 0 | :white_check_mark: |
| Test Case 4  | player: blue, resource: ore, internal player map: each player has 1 ore | internal player map: blue has 4 ore, every one else 0 | :white_check_mark: |
| Test Case 5  | player: red, resource: wool, internal player map: each player has 1 wool | internal player map: red has 4 wool, every one else 0 | :white_check_mark: |
| Test Case 6  | player: red, resource: grain, internal player map: each player has 1 wool | internal player map: each player has 1 wool | :white_check_mark: |

