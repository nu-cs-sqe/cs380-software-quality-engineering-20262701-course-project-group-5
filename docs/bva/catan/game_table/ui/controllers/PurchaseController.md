# Class PurchaseController

Classpath: `catan.game_table.ui.controllers.PurchaseController`

## `public class PurchaseController extends GameController`

Controller class that handles players purchasing items from the bank in a Catan game.

### `protected GameSession gameSession`

See `GameController`.

### `protected Optional<Event> handledEvent`

See `GameController`.

###

`public PurchaseController(GameSession gameSession, PurchaseView purchaseView, PurchaseHelper purchaseHelper)`

Constructs a `PurchaseController` that updates and receives input from `purchaseView`. This controller interacts with
domain representations of the game's players and bank using `purchaseHelper`.

### `public final void update()`

See `GameController`.

### `public final boolean isEventBeingHandled()`

See `GameController`.

### `protected void updateWithoutEvent()`

### `protected boolean canHandleEventType(Event event)`

Returns true if `event` is an instance of `PurchaseEvent`. Returns false otherwise.

### `protected void startHandlingEvent()`

When this method is called, `handledEvent` will be a `PurchaseEvent`, which will contain the `Color` of the player doing
the purchase action. Updates this
controller's stored `PurchaseView` instance to display the UI for purchasing items, showing the costs of each item, as
well the contents of the player's own inventory.

Throws `IllegalStateException` if called when `handledEvent` does not hold a valid type of event.

### `void onExit()`

Calls `hide` on the stored `PurchaseView` instance. Calls `finishHandlingEvent`.

### `void onPurchase(String itemID)`

Translates `itemID` to a `Buyable` item and tries to conduct the purchase of the item via the stored `PurchaseHelper`
instance. Calls `finishHandlingEvent`.

Updates the stored `PurchaseView` to inform the user the given item is invalid, the given item is too expensive, or the
given item is not buyable at that time.

If a placeable `Piece` item is purchased, a corresponding `PlacementEvent` is inserted into the game's event queue.

Throws `IllegalStateException` if called when `handledEvent` does not hold a valid type of event.

### `protected final void finishHandlingEvent()`

See `GameController`.

## Boundary-Value Analysis

### Test:

`public PurchaseController(GameSession gameSession, PurchaseView purchaseView, PurchaseHelper purchaseHelper)`

|             | Inputs                     | Expected output                                                                 | Implemented? |
|-------------|----------------------------|---------------------------------------------------------------------------------|--------------|
| Test Case 1 | This constructor is called | `onPurchase` is passed as a callback to `setPurchaseCallback` on `purchaseView` | :x:          |

### Test: `protected void updateWithoutEvent()`

|             | Inputs                | Expected output        | Implemented? |
|-------------|-----------------------|------------------------|--------------|
| Test Case 1 | This method is called | Nothing happens at all | :x:          |

### Test: `protected boolean canHandleEventType(Event event)`

|             | Inputs                           | Expected output | Implemented? |
|-------------|----------------------------------|-----------------|--------------|
| Test Case 1 | `Event` is a `PurchaseEvent`     | true            | :x:          |
| Test Case 2 | `Event` is not a `PurchaseEvent` | false           | :x:          |

### Test: `protected void startHandlingEvent()`

|             | Inputs                                         | Expected output                                                                                                                                                                                           | Implemented? |
|-------------|------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | `handledEvent` does not have a `PurchaseEvent` | `IllegalStateException`                                                                                                                                                                                   | :x:          |
| Test Case 2 | `handledEvent` has a `PurchaseEvent`           | `getBuyableItems` is called on the stored `PurchaseHelper`. `show` is called on the `PurchaseView`, followed by `showPlayerInventory`, and `showPurchaseOptions` with the IDs of the `Buyable`s in stock. | :x:          |

### Test: `protected void onExit()`

|             | Inputs                                         | Expected output                                                                    | Implemented? |
|-------------|------------------------------------------------|------------------------------------------------------------------------------------|--------------|
| Test Case 1 | `handledEvent` does not have a `PurchaseEvent` | `IllegalStateException`                                                            | :x:          |
| Test Case 2 | `handledEvent` has a `PurchaseEvent`           | `hide` is called on the stored `PlacementView`, and the current event is finished. | :x:          |

### Test: `protected void onPurchase()`

|             | Inputs                                                                                                                                                                        | Expected output                                                                                                      | Implemented? |
|-------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | `handledEvent` does not have a `PurchaseEvent`                                                                                                                                | `IllegalStateException`                                                                                              | :x:          |
| Test Case 2 | `handledEvent` has a `PurchaseEvent`, the type ID of a settlement was passed, the player has enough resources, the player has enough pieces, and the settlement is placeable  | `buySettlement` is called on the stored `PurchaseHelper`, a `PlacementEvent` is inserted, and the event is finished. | :x:          |
| Test Case 3 | `handledEvent` has a `PurchaseEvent`, the type ID of a road was passed, the player has enough resources, the player has enough pieces, and the road is NOT placeable          | No events are inserted, and the event is NOT finished.                                                               | :x:          |
| Test Case 4 | `handledEvent` has a `PurchaseEvent` and the type ID of a city was passed, the player has enough resources, the player does NOT have enough pieces, and the city is placeable | No events are inserted, and the event is NOT finished.                                                               | :x:          |
| Test Case 5 | `handledEvent` has a `PurchaseEvent`, the type ID of a development card was passed, the player has enough resources, and the bank has enough development cards                | `buyDevelopment` is called on the stored `PurchaseHelper`, and the event is finished.                                | :x:          |
| Test Case 6 | `handledEvent` has a `PurchaseEvent`, the type ID of a development card was passed, the player does NOT have enough resources, and the bank has enough development cards      | No events are inserted, and the event is NOT finished.                                                               | :x:          |
| Test Case 7 | `handledEvent` has a `PurchaseEvent`, the type ID of a development card was passed, the player has enough resources, and the bank does NOT have enough development cards      | No events are inserted, and the event is NOT finished.                                                               | :x:          |