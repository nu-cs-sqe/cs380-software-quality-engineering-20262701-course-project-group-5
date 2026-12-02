# Class DevelopmentHelper
Classpath: catan.game_table.domain.development.DevelopmentHelper

## `public class DevelopmentHelper`

Helper class to help deal with development card logic

### `DevelopmentHelper(bank : Bank, playerInventories : Map<Color, PlayerInventory>)`

Constructor

### `getPlayableCards(actor : Color)` : List<DevelopmentType>

Returns a list of playable cards a given player has

### `play(actor : Color, card : Development)` : void

Plays a development card if able, effect depends on the card

### `getPendingEffect()` : Optional<DevelopmentType>

Reports whether there is an active card in play, and if so, what type

### `chooseMonopoly(actor : Color, type : Class<? extends ResourceStack>)` : void

Chooses options required for playing a monopoly card, defers logic to `MonopolyCard`. For Monopoly it involves picking a ResourceStack subclass like `GrainResourceStack` or `OreResourceStack`

### `chooseYearOfPlenty(actor : Color, cards : List<ResourceStack>)` : void

Chooses options required for playing a year of plenty card, defers logic to `YearOfPlentyCard`
For Year of Plenty it eans specifying sum total of 2 resources from the bank to get

### `getRoadsRemaining(actor: Color)` : int

Returns the number of free road placements remaining in the current effect, defers logic to `Bank`

### `getLegalFreeRoads(actor : Color)` : Set<Edge>

Gets legal free roads for a player to play during a `RoadBuilderCard`, defers logic to `PlacementHelper`

### `placeFreeRoad(actor : Color, edge : Edge)` : void

Chooses options required for playing a road builder card, defers logic to `RoadBuilderCard`

### `countVictoryPointCards(player : Color)` : int

Counts up how many victory points a given player would get from their victory point cards


## Boundary-Value Analysis