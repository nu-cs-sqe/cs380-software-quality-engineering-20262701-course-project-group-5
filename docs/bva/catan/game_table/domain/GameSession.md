# Class GameSession

Classpath: catan.game_table.domain.GameSession

All implemented interfaces: `GamePhaseHolder`, `GamePlayersHolder`, `CurrentPlayerHolder`

## `public class GameSession extends Observed`

Class for holding high-level information about the state of a Catan game, and allowing other classes to communicate
indirectly via `Event` instances.

This class exposes an event queue that is intended to be viewed and modified by arbitrarily many `GameController`
instances. By enforcement, the event queue is never empty after an instance of this class is created, so there is always
a "current" event. New events can be queued to the back, or inserted right after the current event, but only the current
event is accessible at any given time. When the current event is done, it is removed, and the queue advances.

### `public GameSession(Map<Color, GamePlayer> sessionPlayers, PlayerTurnQueue turnQueue)`

Constructs a new `GameSession` with the given `sessionPlayers` and turn order described by `PlayerTurnQueue`, a dummy
event in the event queue, and `GamePhase` set to
`SETUP`. The game is not
started yet upon instance creation.

### `public GamePlayer getPlayerWithColor(Color color)`

Returns the `GamePlayer` in the session corresponding to `color`.

Throws `IllegalArgumentException` if the session does not have a player with the given color.

### `public Map<Color, GamePlayer> getPlayers()`

Returns a map corresponding to all players in the session.

### `public Color getCurrentPlayerColor()`

Returns the color of the current player whose turn is active in the session. If the game is not yet started, returns the
color of the player who will go first once the game is started.

Throws `IllegalStateException` if called after the game has been stopped.

### `public void advanceToNextPlayer()`

Changes the current player to be the next player in the session's turn queue.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

### `public void addEventHandler(Observer handler)`

Registers `handler` as a valid potential handler for this session if `beginCurrentEvent`
or `completeCurrentEvent` is called with it as the argument. Does nothing if `handler` was already
registered.

### `public void removeEventHandler(Observer handler)`

Deregisters `handler` as a event handler for this session. Does nothing if `handler` was not registered beforehand.

### `public void startGame()`

Starts the game by advancing the event queue and calling `notifyObservers` until `beginCurrentEvent` is called to
indicate an event is being handled.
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

Throws `IllegalStateException` if called after the game is already stopped.

### `public void insertFollowupEvents(List<Event> events)`

Inserts all the `Event`s in `events` directly after the current event in the queue, in the order that they appear
indexed in the list. If `events` is empty, nothing happens.

Throws `IllegalStateException` if called after the game is already stopped.

### `public Event peekCurrentEvent()`

Returns the current event.

Throws `IllegalStateException` if called after the game is already stopped.

### `public void beginCurrentEvent(Observer handler)`

Records that the current event is being handled by `handler`, which must already be declared an event handler of this
`GameSession` via `addEventHandler`.

This method can be called by any number handlers for a given current
event, but the event queue may only advance once `completeCurrentEvent` is called by all the same handlers.

Throws `IllegalArgumentException` if `handler` is not a handler of this object.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped, or if
`handler` has already called this method for the current event.

### `public void completeCurrentEvent(Observer handler)`

Records that the current event is done being handled by `handler`. If there are subsequently no remaining handlers for
this event, the event queue advances and observers are notified via `notifyObservers` until `beginCurrentEvent` is
called on a later event.

Throws `IllegalArgumentException` if `handler` is not a handler of this object, if `handler` was not passed to a prior
call to `beginCurrentEvent` for the current event, or if this method was already called with `handler`.

Throws `IllegalStateException` if called before the game has started, or after the game is already stopped.

Throws `NoSuchElementException` if the event queue becomes empty.

## Boundary-Value Analysis

General Note: Many cases require checking for `notifyObservers` to be called, but because `notifyObservers` is not
public in `Observed`, a check for the call to `Observer#update` is the next best option.

### Test: `public GamePlayer getPlayerWithColor(Color color)`

|             | State of the System                                                | Expected output                        | Implemented? |
|-------------|--------------------------------------------------------------------|----------------------------------------|--------------|
| Test Case 1 | `GameSession` initialized with a `RED` player, called with `RED`   | Corresponding `GamePlayer` is returned | :white_check_mark:          |
| Test Case 2 | `GameSession` initialized with a `RED` player, called with `WHITE` | `IllegalArgumentException`             | :white_check_mark:          |

### Test: `public Color getCurrentPlayerColor()`

Note: Partial implementation of `startGame` and `stopGame` is necessary.

|             | State of the System                                               | Expected output                                                                                     | Implemented? |
|-------------|-------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | `GameSession` just initialized                                    | `PlayerTurnQueue#getCurrentPlayerColor` called on the injected object, and result returned directly | :white_check_mark:          |
| Test Case 2 | `GameSession` initialized and `startGame` called                  | `PlayerTurnQueue#getCurrentPlayerColor` called on the injected object, and result returned directly | :white_check_mark:          |
| Test Case 3 | `GameSession` initialized, `startGame` and then `stopGame` called | `IllegalStateException`                                                                             | :white_check_mark:          |

### Test: `public Color advanceToNextPlayer()`

Note: Partial implementation of `startGame` and `stopGame` is necessary.

|             | State of the System                                               | Expected output                                                      | Implemented? |
|-------------|-------------------------------------------------------------------|----------------------------------------------------------------------|--------------|
| Test Case 1 | `GameSession` just initialized                                    | `IllegalStateException`                                              | :white_check_mark:          |
| Test Case 2 | `GameSession` initialized, `startGame` called                     | `PlayerTurnQueue#advanceCurrentPlayer` called on the injected object | :white_check_mark:          |
| Test Case 3 | `GameSession` initialized, `startGame` and then `stopGame` called | `IllegalStateException`                                              | :white_check_mark:          |

### Test: `public void addEventHandler(Observer handler)`

Note: Verifying that `addObserver` is not called is only a sanity check. The implementation of the actual side effect of
this method is enforced by other tests.

|             | State of the System                  | Expected output                         | Implemented? |
|-------------|--------------------------------------|-----------------------------------------|--------------|
| Test Case 1 | Just called with `handler`           | Nothing fails. `addObserver` not called | :white_check_mark:          |
| Test Case 2 | Called with `handler` twice in a row | Nothing fails                           | :white_check_mark:          |

### Test: `public void removeEventHandler(Observer handler)`

Note: Verifying that `removeObserver` is not called is only a sanity check. The implementation of the actual side effect
of this method is enforced by other tests.

|             | State of the System                  | Expected output                            | Implemented? |
|-------------|--------------------------------------|--------------------------------------------|--------------|
| Test Case 1 | Just called with `handler`           | Nothing fails. `removeObserver` not called | :white_check_mark:          |
| Test Case 2 | Called with `handler` twice in a row | Nothing fails                              | :white_check_mark:          |

### Test: `public void startGame()`

Note: Cases 2-6 require significant partial implementation of `queueLaterEvent`, and implementation of
`addEventHandler`. Cases 3-6 require partial
implementation of `beginCurrentEvent`.

|             | State of the System                                                                                                                                             | Expected output                                                  | Implemented? |
|-------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------|------------------------------------------------------------------|--------------|
| Test Case 1 | This `GameSession` is initialized, but no more events are queued                                                                                                | `NoSuchElementException`                                         | :white_check_mark:          |
| Test Case 2 | This `GameSession` is initialized, and a `FreePlayEvent` is added to the queue via `queueLaterEvent`, but no registered handlers will handle `FreePlayEvent`    | `notifyObservers` is called once, then `NoSuchElementException`  | :white_check_mark:          |
| Test Case 3 | This `GameSession` is initialized, and two `FreePlayEvent` are added to the queue via `queueLaterEvent`, but no registered handlers will handle `FreePlayEvent` | `notifyObservers` is called twice, then `NoSuchElementException` | :white_check_mark:          |
| Test Case 4 | This `GameSession` is initialized, a `FreePlayEvent` is added to the queue via `queueLaterEvent`, and a handler is registered that will handle `FreePlayEvent`  | `notifyObservers` is called once, and nothing fails              | :white_check_mark:          |
| Test Case 5 | Called TWICE in an otherwise safe situation (see Test Case 3)                                                                                                   | `IllegalStateException`                                          | :white_check_mark:          |
| Test Case 6 | Called after `stopGame` in an otherwise safe situation (see Test Case 3)                                                                                        | `IllegalStateException`                                          | :white_check_mark:          |

### Test: `public void stopGame()`

|             | State of the System                            | Expected output         | Implemented? |
|-------------|------------------------------------------------|-------------------------|--------------|
| Test Case 1 | Called just after `GameSession` is initialized | `IllegalStateException` | :white_check_mark:          |
| Test Case 2 | Called after `startGame` is called             | Nothing fails           | :white_check_mark:          |
| Test Case 3 | Called twice after `startGame` is called       | `IllegalStateException` | :white_check_mark:          |

### Test: `public GamePhase getGamePhase()`

N/A

### Test: `public void setGamePhase(GamePhase gamePhase)`

N/A

### Test: `public void queueLaterEvent(Event event)`

Note: All cases except case 5 require implementations of `peekCurrentEvent` and `addEventHandler`. Cases 2-4 require an
essentially-complete
`startGame` implementation. Cases 3-4 require a `completeCurrentEvent` implementation. Case 5 requires partial
implementations of `startGame` and `stopGame`.

|             | State of the System                                                                                                                                                                                                                           | Expected output                                                                                                                                                                  | Implemented? |
|-------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | Called with a `FreePlayEvent` before game is started                                                                                                                                                                                          | A subsequent call to `peekCurrentEvent` still returns the initial `StartGameEvent`                                                                                               | :white_check_mark:          |
| Test Case 2 | Called with a `FreePlayEvent` before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called                                                                                                     | A subsequent call to `peekCurrentEvent` returns the `FreePlayEvent`                                                                                                              | :x:          |
| Test Case 3 | Called with a `FreePlayEvent` before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called. Called again with a new `FreePlayEvent`, and then `completeCurrentEvent` is called                 | A subsequent call to `peekCurrentEvent` returns the second `FreePlayEvent`                                                                                                       | :x:          |
| Test Case 4 | Called with a `FreePlayEvent` before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called. Called twice more, each time with a new `FreePlayEvent`, and then `completeCurrentEvent` is called | A subsequent call to `peekCurrentEvent` returns the second `FreePlayEvent`. Then after another `completeCurrentEvent` call, `peekCurrentEvent` returns the third `FreePlayEvent` | :x:          |
| Test Case 5 | Called after `startGame` and `stopGame`                                                                                                                                                                                                       | `IllegalStateException`                                                                                                                                                          | :x:          |

### Test: `public void insertFollowupEvents(List<Event> events)`

Note: All cases except case 7 require implementations of `peekCurrentEvent` and `addEventHandler`. Cases 2-6 require an
essentially-complete
`startGame` implementation. Cases 3-6 require a `completeCurrentEvent` implementation. Case 7 requires partial
implementations of `startGame` and `stopGame`.

|             | State of the System                                                                                                                                                                                                                                                                   | Expected output                                                                                                                                                                                    | Implemented? |
|-------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | Called with a list containing a `FreePlayEvent` before game is started                                                                                                                                                                                                                | A subsequent call to `peekCurrentEvent` still returns the initial `StartGameEvent`                                                                                                                 | :x:          |
| Test Case 2 | Called with a list containing a `FreePlayEvent` before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called                                                                                                                           | A subsequent call to `peekCurrentEvent` returns the `FreePlayEvent`                                                                                                                                | :x:          |
| Test Case 3 | Called with a list containing a `FreePlayEvent` before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called. Called again with a new list containing a new `FreePlayEvent`, and then `completeCurrentEvent` is called                 | A subsequent call to `peekCurrentEvent` returns the second `FreePlayEvent`                                                                                                                         | :x:          |
| Test Case 4 | Called with a list containing a `FreePlayEvent` before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called. Called twice more, each time with a new list containing a new `FreePlayEvent`, and then `completeCurrentEvent` is called | A subsequent call to `peekCurrentEvent` returns the THIRD `FreePlayEvent`. Then after another `completeCurrentEvent` call, `peekCurrentEvent` returns the SECOND `FreePlayEvent`                   | :x:          |
| Test Case 5 | Called with a list containing two distinct `FreePlayEvent` objects before game is started. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called                                                                                                        | A subsequent call to `peekCurrentEvent` returns the first `FreePlayEvent`, in original list order. Then after a `completeCurrentEvent` call, `peekCurrentEvent` returns the second `FreePlayEvent` | :x:          |
| Test Case 6 | Called with a list containing a `FreePlayEvent` before game is started. Called again with an empty list. A handler that will handle `FreePlayEvent` is registered, and `startGame` is called                                                                                          | A subsequent call to `peekCurrentEvent` returns the `FreePlayEvent`                                                                                                                                | :x:          |
| Test Case 7 | Called after `startGame` and `stopGame`                                                                                                                                                                                                                                               | `IllegalStateException`                                                                                                                                                                            | :x:          |

### Test: `public Event peekCurrentEvent()`

Note: Case 2 requires partial implementations of `startGame` and `stopGame`.

|             | State of the System                     | Expected output                          | Implemented? |
|-------------|-----------------------------------------|------------------------------------------|--------------|
| Test Case 1 | Called before game is started           | The initial `StartGameEvent` is returned | :white_check_mark:          |
| Test Case 2 | Called after `startGame` and `stopGame` | `IllegalStateException`                  | :white_check_mark:          |

### Test: `public void beginCurrentEvent(Observer handler)`

Note: Cases 1-2 require partial implementations of `startGame` and `stopGame`. Cases 3-5 require a better implementation
of
`startGame`. Cases 3-5 require an implementation of `addEventHandler`. Case 5 requires an implementation of
`removeEventHandler`.

|             | State of the System                                                                                                                                                                                                                                                                                                      | Expected output            | Implemented? |
|-------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------|--------------|
| Test Case 1 | Called before game is started                                                                                                                                                                                                                                                                                            | `IllegalStateException`    | :white_check_mark:          |
| Test Case 2 | Called after `startGame` and `stopGame`                                                                                                                                                                                                                                                                                  | `IllegalStateException`    | :white_check_mark:          |
| Test Case 3 | `handler` is an object that will try to handle `FreePlayEvent` and will never finish. `FreePlayEvent` is queued, `handler` is added as an observer with `addObserver`, and `startGame` is called. Called with `handler`, which is not registered with `addEventHandler`                                                  | `IllegalArgumentException` | :x:          |
| Test Case 4 | `handler` is an object that will try to handle `FreePlayEvent` and will never finish. `FreePlayEvent` is queued, `handler` is added as a proper handler with `addObserver` and `addEventHandler`, and `startGame` is called. Called with `handler`                                                                       | Nothing fails              | :x:          |
| Test Case 4 | `handler` is an object that will try to handle `FreePlayEvent` and will never finish. `FreePlayEvent` is queued, both `handler` and a second observer that will handle `FreePlayEvent` are added with `addObserver` and `addEventHandler`, and `startGame` is called. Called with both `handler` and the second observer | Nothing fails              | :x:          |
| Test Case 5 | `handler` is an object that will try to handle `FreePlayEvent` and will never finish. `FreePlayEvent` is queued, `handler` is added with `addObserver` and `addEventHandler`. `removeEventHandler` is immediately called with `handler`, and `startGame` is called. Called with `handler`.                               | `IllegalArgumentException` | :x:          |

### Test: `public void completeCurrentEvent(Observer handler)`

Note: Cases 1-2 require partial implementations of `startGame` and `stopGame`. Cases 3-7 require a better implementation
of
`startGame`. Cases 3-7 require an implementation of `addEventHandler` and `beginCurrentEvent`.

|             | State of the System                                                                                                                                                                                                                                                                                                                                                                                                                  | Expected output                                                                                                         | Implemented? |
|-------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------|--------------|
| Test Case 1 | Called before game is started                                                                                                                                                                                                                                                                                                                                                                                                        | `IllegalStateException`                                                                                                 | :white_check_mark:          |
| Test Case 2 | Called after `startGame` and `stopGame`                                                                                                                                                                                                                                                                                                                                                                                              | `IllegalStateException`                                                                                                 | :white_check_mark:          |
| Test Case 3 | `handler` is an object that will try to handle `FreePlayEvent`, and will finish immediately the first time and do nothing any later times. `FreePlayEvent` is queued, `handler` is added as a proper handler with `addObserver` and `addEventHandler`, `startGame` is called, and `beginCurrentEvent` is safely called with `handler`. Called with `handler`                                                                         | `notifyObservers` is called once, then `NoSuchElementException`                                                         | :x:          |
| Test Case 4 | `FreePlayEvent` is queued, a different observer that will handle `FreePlayEvent` is added with `addObserver` and `addEventHandler`, `startGame` is called, and `beginCurrentEvent` is safely called with the second observer. Called with `handler`, which is not properly registered                                                                                                                                                | `IllegalArgumentException`                                                                                              | :white_check_marlk:          |
| Test Case 5 | `FreePlayEvent` is queued, both `handler` and a second observer that will handle `FreePlayEvent` are added with `addObserver` and `addEventHandler`, `startGame` is called, and `beginCurrentEvent` is safely called with the second observer. Called with `handler`, which is not handling this event                                                                                                                               | `IllegalArgumentException`                                                                                              | :x:          |
| Test Case 6 | `handler` is an object that will try to handle `FreePlayEvent`, and will finish immediately the first time and do nothing any later times. Two `FreePlayEvent` objects are queued, `handler` is added with `addObserver` and `addEventHandler`, `startGame` is called, and `beginCurrentEvent` is called with `handler`. Called with `handler`.                                                                                      | `notifyObservers` is called once, and nothing fails                                                                     | :white_check_mark:          |
| Test Case 7 | `handler` is an object that will try to handle `FreePlayEvent`, and will finish immediately the first time and do nothing any later times. `FreePlayEvent` is queued, both `handler` and a second observer that will handle `FreePlayEvent` are added with `addObserver` and `addEventHandler`, `startGame` is called, and `beginCurrentEvent` is safely called with both `handler` and second observer. Called with `handler` TWICE | Nothing fails after the first call. `IllegalArgumentException` on the second call (and `notifyObservers` is NOT called) | :x:          |