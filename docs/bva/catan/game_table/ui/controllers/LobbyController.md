# Class LobbyController

Classpath: catan.game_table.ui.controllers.LobbyController

## `public class LobbyController`

The `LobbyController` links the `LobbyView` and `Main`. When changes to player number, color selection, or 
language are made in `LobbyView`, the `LobbyController` triggers the view to update. Once the players enter 
all the relevant information and hits start, `LobbyView` prompts `LobbyController` queue an event to begin the game.

### `public LobbyController(LobbyView lobbyView )`
The constructor take in a `LobbyView` and assigns it to local private fields so that
the event driven methods can access their relevant data as players enter information.

### `public void update()`
Update is final in the `GameController` abstract class, but its effects differ based on controller because of the
implementation of the various abstract methods. In the `LobbyController`, the function calls `updateWithoutEvent()`
so the `lobbyView` can be updated prior to any event handling occurring. It then peeks at the head event and calls
`shouldHandleEvent()` on it (which should then call `canHandleEventType()`) to see if this event is within the scope
of `LobbyController`'s domain, ie if the event is a `StartGameEvent`. If it is, call `declareHandlingEvent()` to 
assign `eventHandled` and then calls `startHandlingEvent()` to enact the relevant domain logic.

### `protected void updateWithoutEvent()`
Regardless of what event is occurring, this function should always call `LobbyView:show`, to update the view with
any changes that might have occurred from other actions.

### `protected boolean canHandleEventType(Event event)`
The method returns true if the passed in `event` should be handled in the domain of the `LobbyController`.
As this class oversees the starting of the game, its only relevant Event is a `StartGameEvent`. The passed 
in `event`'s type is checked against a private list of these event types and if it matches one of them, 
true is returned. If there's no match, false is returned.

### `protected void startHandlingEvent()`
Given the `handledEvent`, updates the view or inserts appropriate events to correspond to players actions. Since
`LobbyController` handles information gathering, it calls to `LobbyView:getPlayerCount(List<PlayerData> playerList)`, 
which will handle getting the number of players (subsequent calls to other view functions will gather color/names). The 
resulting information will be handled later in the `handleStartGame()` function.

### `protected void handleStartGame()`
Creates a `PlayerTurnQueue` and then uses it as a parameter to construct a `GameSession`. Calls `GameSession:startGame()`
and then `GameSession:queueLaterEvent()`, passing it a `FreePlayEvent` for the first player.

### Method under test: `updateWithoutEvent()`

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | state of: `LobbyView` | `LobbyView::show` is called | :white_check_mark: |


## Method under test: `canHandleEventType(Event event)`

**Step 1: Inputs / outputs**

| Inputs | Outputs |
|--------|---------|
| `event: Event` | a value indicating if the event should be handled by `LobbyController` |

**Step 2: Data types**

| Variable | Type |
|----------|------|
| Input   | Cases |
| Output  | Boolean |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input | `StartGameEvent`, non domain event (for example a `FreePlayEvent`) |
| Output | True, False |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `StartGameEvent` | true | :white_check_mark: |
| Test Case 2  | `FreePlayEvent` | false | :white_check_mark: |


### Method under test: `startHandlingEvent()`

**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| state of: `handledEvent` | state of: `LobbyView` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: `handledEvent`  | Cases |
| Output: `LobbyView` | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: `handledEvent` | `StartGameEvent` |
| Output: `LobbyView` | `show()` is called |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `handledEvent`: `StartGameEvent` | `LobbyView`: `show()` is called | :white_check_mark: |


### Method under test: `handleStartGame()`

**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| state of: `playerMap`, `colorList` | state of: `PlayerTurnQueue`, `GameSession` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: `playerMap`  | Cases |
| Input: `colorList`  | Cases |
| Output: `PlayerTurnQueue`  | Cases |
| Output: `GameSession`  | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: `playerMap` | the list is valid |
| Input: `colorList`  | list is valid |
| Output: `PlayerTurnQueue`  | the turn queue is created |
| Output: `GameSession`  | the game session is created, `startGame()` is called |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `playerList` : the list is valid | `LobbyView`: getters for `playerMap` and `colorList` are called `PlayerTurnQueue`: the turn queue is created, `GameSession`: the game session is created, `startGame()` is called | :x: |