# Class RoadBuilderCard
Classpath: catan.game_table.domain.development.RoadBuilderCard


## `public class RoadBuilderCard`

Holds logic for a road builder card, inherits `Development`

### `public buildRoads(actor : Color, edges : List<Edge>)`: void

Builds roads at given edges, defers logic to `PlacementHelper`. Sets `isFinished` to true

### `public beginEffect()`: void

Uses `DevelopmentHelper` implementation (does nothing)

### `public getType()`: DevelopmentType

Returns `DevelopmentType.ROAD_BUILDER`

## Boundary-Value Analysis

### Test: `public buildRoads(actor : Color, edges : List<Edge>)`: void

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| actor, edges | call to placement helper, internal isFinished  |


**Step 2: Data types**
| Variable | Type |
|---|---|
| type | class type |
| actor | color enum |
| edges | collection of edges |
| internal isFinished | boolean |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| actor | blue, none |
| edges | 1 edges, 2 edges, 3 edges (2 is correct, specified in a constant)  |



**Step 4: Each choice**

|              | Inputs                                                                                        | Expected output                                                                 | Implemented?       |
|--------------|-----------------------------------------------------------------------------------------------|-----------------------------------
----------------------------------------------|--------------------|
| Test Case 1 | actor: none  | `Exception(player cannot be none)` | :x: |
| Test Case 2 | actor: blue, edges: list of 1 edge | `Exception(Road builder requires 2 edges be built)` | :x: |
| Test Case 3 | actor: blue, edges: list of 3 edges | `Exception(Road builder requires 2 edges be built)` | :x: |
| Test Case 4 | actor: blue, edges: list of 3 edges | `Exception(Road builder requires 2 edges be built)` | :x: |
| Test Case 5 | actor: blue, edges: list of 2 edges | 2 calls to `PlacementHelper.place`, isFinished = true | :x: |