# Class RoadBuilderCard
Classpath: catan.game_table.domain.development.RoadBuilderCard


## `public class RoadBuilderCard`

Holds logic for a road builder card, inherits `Development`

### `public buildRoads(actor : Color, edge : List<Edge>)`: void

Builds roads at given edges, defers logic to `PlacementHelper`

### `package private finishEffect()`: void

Called by `DevelopmentHelper` to signal that this card is done

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public getType()`: DevelopmentType

Returns the card development type

## Boundary-Value Analysis