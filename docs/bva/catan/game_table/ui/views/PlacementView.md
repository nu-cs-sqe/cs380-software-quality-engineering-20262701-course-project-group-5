# Class PlacementView

Classpath: `catan.game_table.ui.views.PlacementView`

All implemented interfaces: `View`

## `public class PlacementView`

View class that shows UI for placing pieces on the board in a Catan game.

### `public PlacementView(ResourceBundle translations, Set<String> locationIDs)`

Constructs a `PlacementView` instance using `translations` for text shown to the user, and `locationIDs` for the set of
locations where pieces can be placed on the board.

### `void showValidSpots(Set<String> locationIDs)`

Indicates to the user that the locations with the given `locationIDs` are valid spots.