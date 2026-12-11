# Class GameController

Classpath: catan.game_table.domain.GameController

All implemented interfaces: `Observer`

## `public abstract class GameController`

Parent class of all controllers that may view and modify the state of a Catan game, through accessing the internal state
and using the `Event` queue of a shared `GameSession` instance.

This class implements `Observer`, and is designed to be registered as an observer of the main `GameSession` instance,
and of any other objects that it needs to take information from.

This class defines the `update` method to check the `GameSession`'s event queue and determine whether it should handle
the current `Event`. A series of methods are called in `update`, which subclasses may override to define additional
update behavior, the types of events that it can handle, and the initial behavior of handling a given event type.

### `protected GameSession gameSession`

The `GameSession` that this controller views and modifies.

### `protected Optional<Event> handledEvent`

A `Optional` holder for the event that this controller currently handles. If this controller is not handling an event,
then this field will be an empty `Optional`.

### `public GameController(GameSession gameSession)`

Constructs a `GameController` that looks at the given `GameSession`.

### `public final void update()`

Calls methods for immediate update logic and potential event handling. This method first executes `updateWithoutEvent`.
Then, if the current event within `gameSession` is able to be immediately handled by this controller, it will notify
`gameSession` and start handling its current event via the logic defined in `startHandlingEvent`.

### `public final boolean isEventBeingHandled()`

Returns true if `handledEvent` is present. Returns false otherwise.

### `protected void updateWithoutEvent()`

Does nothing by default. This method is meant to be overridden by subclasses, in order to define update logic that
should always run regardless of the state of current event handling.

The logic defined in this method should never modify the state of `gameSession`.

### `protected abstract boolean canHandleEventType(Event event)`

Should return true if and only if the provided `event` is of a type that this controller is able to handle.

### `protected abstract void startHandlingEvent()`

Should define behavior for immediately after `handledEvent` has been set, and this controller has already notified
`gameSession` that it is handling the current event.

### `protected final void finishHandlingEvent()`

Notifies `gameSession` that this controller is done handling `handledEvent`, and resets `handledEvent` to empty. If
`startHandlingEvent` has been called, then this method must eventually be called to advance the state of the game.

Event logic should be utilized such that there is at least one subsequent event in `gameSession`'s queue when this
method is called.

Throws `IllegalStateException` if `handledEvent` is empty.

## Boundary-Value Analysis

### Test: `public final void update()`

Note: partial mocking must be used when writing unit tests in order to expect the internal method calls.

|             | Inputs                                                                                                                                                        | Expected output                                                                                                                                                                                                                                                                   | Implemented?       |
|-------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `handledEvent` is empty, `gameSession` has a current event that this controller CANNOT handle                                                                 | `updateWithoutEvent` is called, then `peekCurrentEvent` is called on `gameSession`, then `canHandleEventOfType` is called with the current event. `handledEvent` stays empty                                                                                                      | :white_check_mark: |
| Test Case 2 | `handledEvent` is empty, `gameSession` has a current event that this controller CAN handle, and the current event has not yet been handled by this controller | `updateWithoutEvent` is called, then `peekCurrentEvent` is called on `gameSession`, then `canHandleEventOfType` is called with the current event. `beginCurrentEvent` is called on `gameSession`, `handledEvent` is set to the current event, then `startHandlingEvent` is called | :white_check_mark: |
| Test Case 3 | `handledEvent` is NOT empty, `gameSession` has a current event that this controller CAN handle                                                                | `updateWithoutEvent` is called, and `handledEvent` stays the same                                                                                                                                                                                                                 | :white_check_mark: |
| Test Case 4 | `handledEvent` is empty, `gameSession` has a current event that this controller CAN handle, but the current event has already been handled by this controller | `updateWithoutEvent` is called, then `peekCurrentEvent` is called on `gameSession`. `handledEvent` stays empty                                                                                                                                                                    | :white_check_mark: |

### Test: `public final boolean isEventBeingHandled()`

|             | Inputs                    | Expected output | Implemented?       |
|-------------|---------------------------|-----------------|--------------------|
| Test Case 1 | `handledEvent` is present | True            | :white_check_mark: |
| Test Case 2 | `handledEvent` is empty   | False           | :white_check_mark: |

### Test: `protected void updateWithoutEvent()`

|             | Inputs                | Expected output        | Implemented?       |
|-------------|-----------------------|------------------------|--------------------|
| Test Case 1 | This method is called | Nothing happens at all | :white_check_mark: |

### Test: `protected final void finishHandlingEvent()`

|             | Inputs                      | Expected output                                                                      | Implemented?       |
|-------------|-----------------------------|--------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `handledEvent` is empty     | `IllegalStateException`                                                              | :white_check_mark: |
| Test Case 2 | `handledEvent` is not empty | `completeCurrentEvent` is called on `gameSession` and `handledEvent` is set to empty | :white_check_mark: |
