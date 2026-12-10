# Class PlacementController

Classpath: `catan.game_table.ui.controllers.PlacementController`

## `public class PlacementController extends GameController`

Controller class that handles placing pieces on the board in a Catan game.

### `protected GameSession gameSession`

See `GameController`.

### `protected Optional<Event> handledEvent`

See `GameController`.

###
`public PlacementController(GameSession gameSession, PlacementView placementView, PlacementHelper placementHelper, LocationMap locationMap, LongestRoadHelper longestRoadHelper)`

Constructs a `PlacementController` that updates and receives input from `placementView`. This controller interacts with
the board using `placementHelper`. It translates location IDs to `Location` objects with `locationMap` in order to
interface between `placementView` and `placementHelper`.

### `public final void update()`

See `GameController`.

### `public final boolean isEventBeingHandled()`

See `GameController`.

### `protected void updateWithoutEvent()`

Calls `update` on the stored `PlacementView`.

### `protected boolean canHandleEventType(Event event)`

Returns true if `event` is an instance of `PlacementEvent`. Returns false otherwise.

### `protected void startHandlingEvent()`

When this method is called, `handledEvent` will be a `PlacementEvent`, which will contain a `Piece`. Updates this
controller's stored `PlacementView` instance to display the UI for placing pieces on the board, showing the valid
locations that the piece can be placed on the board via the stored `PlacementHelper` instance.

Throws `IllegalStateException` if called when `handledEvent` does not hold a valid type of event.

### `void onPlace(String locationID)`

Translates `locationID` to a `Location` to place the `Piece` contained within `handledEvent`. Places the piece on the
board via the stored `PlacementHelper` instance. Calls `finishHandlingEvent`.

Throws `IllegalStateException` if called when `handledEvent` does not hold a valid type of event.

### `protected final void finishHandlingEvent()`

See `GameController`.

### Test:
`public PlacementController(GameSession gameSession, PlacementView placementView, PlacementHelper placementHelper, LocationMap locationMap, LongestRoadHelper longestRoadHelper)`

|             | Inputs                     | Expected output                                                            | Implemented?       |
|-------------|----------------------------|----------------------------------------------------------------------------|--------------------|
| Test Case 1 | This constructor is called | `onPlace` is passed as a callback to `setPlaceCallback` on `placementView` | :white_check_mark: |

### Test: `protected void updateWithoutEvent()`

|             | Inputs                | Expected output        | Implemented?       |
|-------------|-----------------------|------------------------|--------------------|
| Test Case 1 | This method is called | Nothing happens at all | :white_check_mark: |

### Test: `protected boolean canHandleEventType(Event event)`

|             | Inputs                            | Expected output | Implemented?       |
|-------------|-----------------------------------|-----------------|--------------------|
| Test Case 1 | `Event` is a `PlacementEvent`     | true            | :white_check_mark: |
| Test Case 2 | `Event` is not a `PlacementEvent` | false           | :white_check_mark: |

### Test: `protected void startHandlingEvent()`

|             | Inputs                                           | Expected output                                                                                                                                                                                                                                                                          | Implemented?       |
|-------------|--------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `handledEvent` does not have a  `PlacementEvent` | `IllegalStateException`                                                                                                                                                                                                                                                                  | :white_check_mark: |
| Test Case 2 | `handledEvent` has a `PlacementEvent`            | `getAndCacheValidSpots` is called on the stored `PlacementHelper`. `getIDFromLocation` is called on the stored `LocationMap` for each location. `show` is called on the `PlacementView`, then `showValidSpots` is called on the stored `PlacementView` with the piece type name and IDs. | :white_check_mark: |

### Test: `void onPlace(String locationID)`

|             | Inputs                                                                                                                                                              | Expected output                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Implemented?       |
|-------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `handledEvent` does not have a  `PlacementEvent`                                                                                                                    | `IllegalStateException`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | :white_check_mark: |
| Test Case 2 | `handledEvent` has a `PlacementEvent` and the piece placed is a road that will not change who has longest road, and the given ID goes to a valid placement location | `getLocationFromID` is called on the stored `LocationMap`. `place` is called on the stored `PlacementHelper` with the piece from `handledEvent` and the proper location. `updateLongestRoad` and `longestRoadChanged` are called on the stored `LongestRoadHelper`. `handledEvent` is reset to empty and `completeCurrentEvent` is called on the `GameSession`. `hide` is called on the `PlacementView`.                                                                                                                                                        | :x:                |
| Test Case 3 | `handledEvent` has a `PlacementEvent` and the piece placed is a road that WILL change who has longest road, and the given ID goes to a valid placement location     | `getLocationFromID` is called on the stored `LocationMap`. `place` is called on the stored `PlacementHelper` with the piece from `handledEvent` and the proper location. `updateLongestRoad` and `longestRoadChanged` are called on the stored `LongestRoadHelper`. `showLongestRoadMessage` is called on the stored `PlacementView`. `insertFollowupEvents` is called on the stored `GameSession` with a `WinCheckEvent`. `handledEvent` is reset to empty and `completeCurrentEvent` is called on the `GameSession`. `hide` is called on the `PlacementView`. | :x:                |
| Test Case 4 | `handledEvent` has a `PlacementEvent` and the piece placed is a settlement, and the given ID goes to a valid placement location                                     | `getLocationFromID` is called on the stored `LocationMap`. `place` is called on the stored `PlacementHelper` with the piece from `handledEvent` and the proper location. `addVictoryPoints` is called on the corresponding `GamePlayer`. `insertFollowupEvents` is called on the stored `GameSession` with a `WinCheckEvent`. `handledEvent` is reset to empty and `completeCurrentEvent` is called on the `GameSession`. `hide` is called on the `PlacementView`.                                                                                              | :white_check_mark: |
| Test Case 5 | `handledEvent` has a `PlacementEvent` and the piece placed is a city, and the given ID goes to a valid placement location                                           | `getLocationFromID` is called on the stored `LocationMap`. `place` is called on the stored `PlacementHelper` with the piece from `handledEvent` and the proper location. `addVictoryPoints` is called on the corresponding `GamePlayer`. `insertFollowupEvents` is called on the stored `GameSession` with a `WinCheckEvent`. `handledEvent` is reset to empty and `completeCurrentEvent` is called on the `GameSession`. `hide` is called on the `PlacementView`.                                                                                              | :white_check_mark: |
| Test Case 6 | `handledEvent` has a `PlacementEvent` and the piece placed is a robber, and the given ID goes to a valid placement location                                         | `getLocationFromID` is called on the stored `LocationMap`. `place` is called on the stored `PlacementHelper` with the piece from `handledEvent` and the proper location. `handledEvent` is reset to empty and `completeCurrentEvent` is called on the `GameSession`. `hide` is called on the `PlacementView`.                                                                                                                                                                                                                                                   | :white_check_mark: |
| Test Case 7 | `handledEvent` has a `PlacementEvent` and the piece placed is a settlement, but the given `locationID` is not a valid placement location                            | `getLocationFromID` is called on the stored `LocationMap`. `place` is called on the stored `PlacementHelper` with the piece from `handledEvent` and the proper location. `showInvalidPlacementMessage` is called on the stored `PlacementView`.                                                                                                                                                                                                                                                                                                                 | :white_check_mark: |
