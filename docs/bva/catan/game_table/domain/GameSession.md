# Class GameSession

Classpath: catan.game_table.domain.GameSession

All implemented interfaces: `GamePhaseHolder`

## `public class GameSession extends Observed`

Class for holding high-level information about the state of a Catan game, and allowing other classes to communicate
indirectly via `Event` instances.

This class exposes an event queue that is intended to be viewed and modified by arbitrarily many `GameController`
instances. By enforcement, the event queue is never empty after an instance of this class is created, so there is always
a "current" event. New events can be queued to the back, or inserted right after the current event, but only the current
event is accessible at any given time. When the current event is done, it is removed, and the queue advances.

### `public GameSession(PlayerEventQueue sessionPlayers)`

Constructs a new `GameSession` with the given `sessionPlayers`, a dummy event in the event queue and `GamePhase` set to
`SETUP`. The game is not
started yet upon instance creation.

### `public Color getCurrentPlayer()`

Returns the color of the current player whose turn is active in the session. If the game is not yet started, returns the
color of the player who will go first once the game is started.

Throws `IllegalStateException` if called after the game has been stopped.

### `public void advanceToNextPlayer()`

Changes the current player to be the next player in the session's turn queue.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

### `@Override public void addObserver(Observer observer)`

Registers `observer` as an observer of this object, which also makes it a valid potential handler if `beginCurrentEvent`
or `completeCurrentEvent` is called with it as the argument.

`Observer#update` will be called on `observer` whenever
`notifyObservers` is called.

### `@Override public void removeObserver(Observer observer)`

Deregisters `observer` as an observer of this object.

### `public void startGame()`

Starts the game by advancing the event queue until `beginCurrentEvent` is called to indicate an event is being handled.
This method should only be called once in the lifetime of this object.

Throws `IllegalStateException` if called after the game is already started or stopped, or if the queue is empty after
advancing.

Throws `NoSuchElementException` if the event queue becomes empty after starting, either due to the lack of added events,
or events being skipped due to not being handled.

### `public void stopGame()`

Stops the game, ending the usage lifetime of this `GameSession` object.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

### `public GamePhase getGamePhase()`

Returns the `GamePhase` stored by this `GameSession` instance.

### `public void setGamePhase(GamePhase gamePhase)`

Sets the `GamePhase` stored by this `GameSession` instance to `gamePhase`.

### `public void queueLaterEvent(Event event)`

Adds `event` to the back of the event queue.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

### `public void insertFollowupEvents(List<Event> events)`

Inserts all the `Event`s in `events` directly after the current event in the queue, in the order that they appear
indexed in the list.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

### `public Event peekCurrentEvent()`

Returns the current event.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

### `public void beginCurrentEvent(Observer handler)`

Records that the current event is being handled by `handler`, which must already be declared an observer of this
`GameSession` via `addObserver`.

This method can be called by any number handlers for a given current
event, but the event queue may only advance once `completeCurrentEvent` is called by all the same handlers.

Throws `IllegalArgumentException` if `handler` is not an observer of this object.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped, or if
`handler` has already called this method for the current event.

### `public void completeCurrentEvent(Observer handler)`

Records that the current event is done being handled by `handler`. If there are subsequently no remaining handlers for
this event, the event queue advances and observers are notified via `notifyObservers` until `beginCurrentEvent` is
called on a later event.

Throws `IllegalArgumentException` if `handler` is not an observer of this object.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped, or if
`handler` has already called this method for the current event.

Throws `NoSuchElementException` if the event queue becomes empty.

## Boundary-Value Analysis

### Test: `public Color getCurrentPlayer()`

Note: Partial implementation of `startGame` and `stopGame` is necessary.

|             | State of the System                                               | Expected output                                                                                | Implemented? |
|-------------|-------------------------------------------------------------------|------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | `GameSession` just initialized                                    | `PlayerTurnQueue#getCurrentPlayer` called on the injected object, and result returned directly | :x:          |
| Test Case 2 | `GameSession` initialized and `startGame` called                  | `PlayerTurnQueue#getCurrentPlayer` called on the injected object, and result returned directly | :x:          |
| Test Case 3 | `GameSession` initialized, `startGame` and then `stopGame` called | `IllegalStateException`                                                                        | :x:          |

### Test: `public Color advanceToNextPlayer()`

Note: Partial implementation of `startGame` and `stopGame` is necessary.

|             | State of the System                                               | Expected output                                                      | Implemented? |
|-------------|-------------------------------------------------------------------|----------------------------------------------------------------------|--------------|
| Test Case 1 | `GameSession` just initialized                                    | `IllegalStateException`                                              | :x:          |
| Test Case 2 | `GameSession` initialized, `startGame` called                     | `PlayerTurnQueue#advanceCurrentPlayer` called on the injected object | :x:          |
| Test Case 3 | `GameSession` initialized, `startGame` and then `stopGame` called | `IllegalStateException`                                              | :x:          |