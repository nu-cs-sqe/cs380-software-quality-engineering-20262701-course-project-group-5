# Class GameTableController extends GameController

Classpath: catan.game_table.ui.controllers.GameTableController

### `public GameTableController(GameTableView gameTableView, GameSession gameSession, GameTableHolder gameTableHolder)`
The constructor take in a`GameTableView` and `GameSession`, and assigns them to local private fields so that 
the event driven methods can access their relevant data to modify the Game Table and update its display. The constructor 
also takes a GameTableHolder object to have access to a GameBoard, and Dice which are assigned 
to local fields so the game table can manipulate and update this data as needed. Within the constructor
two callbacks to the controller in the view are set to deal with input from players.

### `public void update()`
Update is final in the `GameController` abstract class, but its effects differ based on controller because of the
implementation of the various abstract methods. In the `GameTableController`, the function calls `updateWithoutEvent()` 
so the `gameTableView` can be updated prior to any event handling occurring. It then peeks at the head event and calls
`shouldHandleEvent()` on it (which should then call `canHandleEventType()`) to see if this event is within the scope 
of `GameTableController`'s domain, ie if the event is a `FreePlayEvent`, `DiceRollEvent`, or `ProductionEvent`. 
If it is, call `declareHandlingEvent()` to assign `eventHandled` and then calls `startHandlingEvent()` to enact the 
relevant domain logic for the given event.

### `protected void updateWithoutEvent()`
Regardless of what event is occurring, this function should always call `GameTableView:refresh`, to update the view with
any changes that might have occurred from other actions.

### `protected boolean canHandleEventType(Event event)`
The method returns true if the passed in `event` should be handled in the domain of the `GameTableController`. 
As this class oversees the general state of the board during non-action specific play (ie trade or development/building), 
the events it handles are `FreePlayEvent`, `DiceRollEvent`, or `ProductionEvent`. The passed in `event`'s type
is checked against a private list of these event types and if it matches one of them, true is returned. If there's no
match, false is returned.

### `protected void startHandlingEvent()`
Given the `handledEvent`, updates the view or inserts appropriate events to correspond to players actions. There are 4
valid event types and their handling starts as such:

- `FreePlayEvent`: The view of the GameTable should be updated with `GameTableView::displayActionOptions` to show the player valid action they can take during their turn.
- `DiceRollEvent`: The controller calls `Dice:roll()` and displays the outcome to the player via `GameTableView::displayDiceRoll(active player color, int rolledNum)`. If the rolled number is a 7, the events necessary for a Discard are inserted. For any other number a `ProductionEvent` is inserted.
- `ProductionEvent`: With an integer from a `DiceRollEvent`, `GameBoard::produceResourcesForToken` is called to produce resources. `GameTableView:refresh()` is then called to update players view of resources.

### `protected void handleTradeSelect()`
When a player chooses to trade, `GameSession::queueLaterEvent` is called with a `InitiateTradeEvent` to allow the
view and controller to be switched later on and a `FreePlayEvent` to call back to. The current event is then finished.

### `protected void handleDevSelect(DevelopmentType cardType)`
When a player chooses to play dev card, `GameSession::queueLaterEvent` is called with a `DevelopmentPlayEvent` to allow the
view and controller to be switched and a `FreePlayEvent` to call back to. The current event is then finished.

### `protected void handlePurchaseSelect()`
When a player chooses to purchase item, `GameSession::queueLaterEvent` is called with a `PurchaseEvent` to allow the
view and controller to be switched and a `FreePlayEvent` to call back to. The current event is then finished.

### `protected void handleDiceRoll()`
Dice roll events occur automatically at the start of the players turn so they don't have an option to be selected as
and action, they just occur. This function handles that and calls `Dice::rollDice()` to get and integer to pass to
`GameTableView::displayDiceRoll(Color color, int rolledNum)` to tell the player how the roll turned out. If the result
is 7, a `DiscardEvent` and `FreePlayEvent` are inserted, but for any other number `GameSession::insertFollowupEvents` 
is called with a `FreePlayEvent` and `ProductionEvent`. The current event is then finished.

### `protected void handleProduction(int rolledNum)`
Using an integer from a previous dice roll, `GameBoard::produceResourcesForToken()` is called to prompt the resource
production rolled Hexes. Once production completes, `GameTableView::refresh()` is called to show
players how their inventory has updated. The current event is then finished.

### `protected void handleViewSelect()`
Calls `GameTableView::displayBoard(GameBoard board)` to show how the current board looks.

### `protected void onActionSelect(String selectedAction)`
A switch case that routes users through to method that handles the event type they selected. If they made an invalid
selection or entry, an error is shown and they are reprompted to enter another action choice. This is a callback passed
into the `GameControllerView`.

### `protected void onDevTypeSelect(Pair<String,List<DevelopmentType>>)`
Checks if input is a valid number given the number of cards a player has. Errors and reprompts player if not, otherwise
returns the type from the selected index.

## Relevant Event Definitions

### FreePlayEvent
Needs:
- color of active player

### DiceRollEvent
Needs:
- color of rolling player

### ProductionEvent
Needs:
- number of token to produce resources

## Boundary-Value Analysis

### Method under test: `updateWithoutEvent()`

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | state of: `GameTableView` | `GameTableView::refresh` is called | :white_check_mark: |


### Method under test: `canHandleEventType(Event event)`

**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| `event: Event` | a value indicating if the event should be handled by `GameTableController` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input  | Cases |
| Output  | Boolean |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input | `GameTableController` domain events, non domain event (for example a `PlacementEvent`) |
| Output | True, False |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `FreePlayEvent` | true | :white_check_mark: |
| Test Case 2  | `PlacementEvent` | false | :white_check_mark: |
| Test Case 3  | `DiceRollEvent` | true | :white_check_mark: |
| Test Case 4  | `ProductionEvent` | true | :white_check_mark: |

### Method under test: `startHandlingEvent()`

**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| state of: `handledEvent` | state of: `GameTableView` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: `handledEvent`  | Cases |
| Output: `GameTableView` | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: `handledEvent` | `FreePlayEvent`, `DiceRollEvent`, `ProductionEvent` |
| Output: `GameTableView` | `show()` is called, `displayActionOptions()` is called |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `handledEvent`: `FreePlayEvent` | `GameTableView`: `show()` is called `displayActionOptions()` | :white_check_mark: |
| Test Case 2  | `handledEvent`: `DiceRollEvent` | `GameTableView`: `show()` is called | :white_check_mark: |
| Test Case 3  | `handledEvent`: `ProductionEvent` | `GameTableView` : `show()` is called | :white_check_mark: |
| Test Case 4  | `handledEvent`: `WinCheckEvent` | `IllegalStateException` is thrown | :white_check_mark: |


### Method under test: `handleTradeSelect()`
**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| state of: active player color | state of: `GameSession:Deque` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: active player color  | Cases |
| Output  | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: active player color  | the players color is valid ie (Blue) |
| Output | an `InitiateTradeEvent` is queued,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | active player color: Blue | an `InitiateTradeEvent` is queued,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished | :white_check_mark: |


### Method under test: `handleDevSelect(DevelopmentType cardType)`
**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| `cardType`, state of: active player color| state of: `GameSession:Deque` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: `cardType`  | Cases |
| Input: active player color  | Cases |
| Output  | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: `cardType` | the card type is valid |
| Input: active player color  | the players color is valid ie (Blue) |
| Output | a `DevelopmentPlayEvent` is queued,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | trade open: false, active player color: Blue | an `DevelopmentPlayEvent` is queued,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished | :white_check_mark: |


### Method under test: `handlePurchaseSelect()` 
**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| state of: active player color | state of: `GameSession:Deque` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: active player color  | Cases |
| Output: `GameSession:Deque`  | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: active player color  | the players color is valid ie (Blue) |
| Output: `GameSession:Deque` | a `PurchaseEvent` is queued,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | active player color: Blue | `GameSession:Deque`: a `PurchaseEvent` is queued,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished | :white_check_mark: |


### Method under test: `handleDiceRoll()`
**Step 1: Inputs / outputs**

| Inputs | Outputs |
|---|---|
| state of: active player color, dice roll | state of: `GameSession:Deque`, `GameTableView` |

**Step 2: Data types**

| Variable | Type |
|---|---|
| Input: active player color  | Cases |
| Input: dice roll  | Cases |
| Output: `GameSession:Deque`  | Cases |
| Output: `GameTableView`  | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input: active player color  | the players color is valid ie (Blue) |
| Input: dice roll  | Rolls a 7, rolls a non-7 value |
| Output: `GameSession:Deque` | a `ProductionEvent` is queued, a `DiscardEvent` is inserted,  a `FreePlayEvent` is queued, a `FreePlayEvent` is finished, |
| Output: `GameTableView`  | a call to `displayDiceRoll` is made |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | active player color: Blue, dice roll: 7 | `GameTableView`: a call to `displayDiceRoll` is made, `GameSession:Deque`: a `FreePlayEvent` is queued, a `DiceRollEvent` is finished | :white_check_mark:  |
| Test Case 2  | active player color: Blue, dice roll: 2 | `GameTableView`: a call to `displayDiceRoll` is made, `GameSession:Deque`: a `ProductionEvent` is queued,  a `FreePlayEvent` is queued, a `DiceRollEvent` is finished | :white_check_mark: |


### Method under test: `handleProduction(int rolledNum)`
**Step 1: Inputs / outputs**

| Inputs                        | Outputs                                                              |
|-------------------------------|----------------------------------------------------------------------|
| state of: `GameSession:Deque` | state of: `GameSession:Deque`, `GameTableView`,  active `GamePlayer` |

**Step 2: Data types**

| Variable                     | Type  |
|------------------------------|-------|
| Input: `GameSession:Deque`   | Cases |
| Output:  active `GamePlayer` | Cases |
| Output: `GameSession:Deque`  | Cases |
| Output: `GameBoard`          | Cases |
| Output: `GameTableView`      | Cases |

**Step 3: Concrete values**

| Variable                     | Values                                         |
|------------------------------|------------------------------------------------|
| Input: `GameSession:Deque`   | Active event is `ProductionEvent`              |
| Output:  active `GamePlayer` | active player is retrieved                     |
| Output: `GameSession:Deque`  | `ProductionEvent` is finished                  |
| Output: `GameBoard`          | A call to `produceResourcesForToken()` is made |
| Output: `GameTableView`      | a call to `refresh()` is made                  |

**Step 4: Each choice**

|             | Input                              | Expected output                                                                                                                                                                                                                | Implemented?       |
|-------------|------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `Active event is `ProductionEvent` | `GameSession:Deque`:  `ProductionEvent` is finished, `GamePlayer`: active player is retrieved, `GameBoard`: A call to `produceResourcesForToken()` is made, `GameTableView`: a call to `refresh()` is made with the GamePlayer | :white_check_mark: |


### Method under test: `handleViewSelect()`

|             | Input                 | Expected output                                                                                | Implemented?       |
|-------------|-----------------------|------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | state of: `GameBoard` | `GameTableHolder::getGameBoard()` is called and then passed to `GameTableView::displayBoard()` | :white_check_mark: |



### Method under test: `onActionSelect(String selectedAction)`

|             | Input                | Expected output                                                                                                                               | Implemented?       |
|-------------|----------------------|-----------------------------------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `GamePhase:Regular`, `selectedAction`: 1  | `GamePlayer`'s inventory is accessed to get a list of dev cards and passed through to `displayDevCardOptions(List<DevelopmentType> devCards)` | :white_check_mark:                |
| Test Case 2 | `GamePhase:Regular`, `selectedAction`: 2  | `handleDiceRoll` called                                                                                                                       | :white_check_mark: |
| Test Case 3 | `GamePhase:Regular`, `selectedAction`: 3  | `handlePurchaseSelect` called                                                                                                                 | :white_check_mark: |
| Test Case 4 | `GamePhase:Regular`, `selectedAction`: 4  | `handleTradeSelect`                                                                                                                           | :white_check_mark: |
| Test Case 5 | `GamePhase:Regular`, `selectedAction`: 5  | `handleViewSelect`                                                                                                                            | :white_check_mark: |
| Test Case 6 | `GamePhase:Regular`, `selectedAction`: "" | `GameTableView::showError()` called and then `GameTableView::displayActionOptions()` recalled                                                 | :white_check_mark: |
| Test Case 7 | `GamePhase:Regular`, `selectedAction`: 1  | `handleDiceRoll` called                                                                                                                       | :white_check_mark: |
| Test Case 8 | `GamePhase:Setup`, `selectedAction`: 2  | `handleViewSelect`                                                                                                                            | :white_check_mark: |
| Test Case 9 | `GamePhase:Setup`, `selectedAction`: "" | `GameTableView::showError()` called and then `GameTableView::displayActionOptions()` recalled                                                 | :white_check_mark: |

### Method under test: `onDevTypeSelect(Pair<String,List<DevelopmentType>>)`

|             | Input                | Expected output                                                                               | Implemented?       |
|-------------|----------------------|-----------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | `selectedAction`: 1, list size: 3 | Call to `handleDevSelect` with the dev card at index 0 of the list                                                                 | :white_check_mark:                |
| Test Case 2 | `selectedAction`: 2, list size: 1 | `GameTableView::showError()` and then `displayDevCardOptions()` are called         | :white_check_mark:                |
| Test Case 3 | `selectedAction`: -1, list size: 1 | `GameTableView::showError()` and then `displayDevCardOptions()` are called         | :white_check_mark:                |