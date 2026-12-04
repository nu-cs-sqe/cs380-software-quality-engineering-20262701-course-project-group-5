# Class GameTableController extends GameController

Classpath: catan.game_table.ui.controllers.GameTableController

### `public GameTableController(GameTableView gameTableView, GameSession gameSession, GameTableHolder gameTableHolder)`
The constructor take in a`GameTableView` and `GameSession`, and assigns them to local private fields so that 
the event driven methods can access their relevant data to modify the Game Table and update its display. The constructor 
also takes a GameTableHolder object to have access to a Set<PlayerData>, GameBoard, Dice and Bank which are assigned 
to local fields so the game table can manipulate and update this data as needed.

### `public void update()`
Update is final in the `GameController` abstract class, but its effects differ based on controller because of the
implementation of the various abstract methods. In the `GameTableController`, the function calls `updateWithoutEvent()` 
so the `gameTableView` can be updated prior to any event handling occurring. It then peeks at the head event and calls
`shouldHandleEvent()` on it (which should then call `canHandleEventType()`) to see if this event is within the scope 
of `GameTableController`'s domain, ie if the event is a `FreePlayEvent`, `DiceRollEvent`, `ProductionEvent` or `WinEvent`. 
If it is, call `declareHandlingEvent()` to assign `eventHandled` and then calls `startHandlingEvent()` to enact the 
relevant domain logic for the given event.

### `protected void updateWithoutEvent()`
Regardless of what event is occurring, this function should always call `GameTableView:refresh`, to update the view with
any changes that might have occurred from other actions.

### `protected boolean canHandleEventType(Event event)`
The method returns true if the passed in `event` should be handled in the domain of the `GameTableController`. 
As this class oversees the general state of the board during non-action specific play (ie trade or development/building), 
the events it handles are `FreePlayEvent`, `DiceRollEvent`, `ProductionEvent` or `WinEvent`. The passed in `event`'s type
is checked against a private list of these event types and if it matches one of them, true is returned. If there's no
match, false is returned.

### `protected void startHandlingEvent()`
Given the `handledEvent`, updates the view or inserts appropriate events to correspond to players actions. There are 4
valid event types and their handling starts as such:

- `FreePlayEvent`: The view of the GameTable should be updated with `GameTableView::displayActionOptions` to show the player valid action they can take during their turn.
- `DiceRollEvent`: The controller calls `Dice:roll()` and displays the outcome to the player via `GameTableView::displayDiceRoll(active player color, int rolledNum)`. If the rolled number is a 7, the events necessary for a Robbery are inserted. For any other number a `ProductionEvent` is inserted.
- `ProductionEvent`: With an integer from a `DiceRollEvent`, `GameBoard::produceResourcesForToken` is called to produce resources. `GameTableView:refresh()` is then called to update players view of resources.
- `WinEvent`: The win event carries the color of the player who has won and calls `GameTableView::displayWinner()` to display a message indicating the player is victorious.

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

### WinEvent
Needs:
- color of winning player

## Boundary-Value Analysis

### Method under test: `updateWithoutEvent()`

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | state of: `GameTableView` | `GameTableView::refresh` is called | :x: |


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
| Test Case 1  | `FreePlayEvent` | true | :x: |
| Test Case 2  | `DiceRollEvent` | true | :x: |
| Test Case 3  | `ProductionEvent` | true | :x: |
| Test Case 4  | `PlacementEvent` | false | :x: |

### Method under test: `startHandlingEvent()`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| state of: `handledEvent`, player actions | state of: `GameSession::eventDeque`, `GameTableView` |

**Step 2: Data types**
| Variable | Type |
|---|---|
| Input: `handledEvent`  | Cases |
| Input/Outcome: player actions  | Cases |
| Output: `GameSession::eventDeque` | Cases |
| Outcome/Output: `GameTableView` | Cases |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| Input/Outcome: `handledEvent` | `FreePlayEvent`, `DiceRollEvent`, `ProductionEvent`, `WinEvent` |
| Input/Action: player actions | selects to roll dice and rolls 7, selects to roll dice and rolls non-7, selects to trade, selects to purchase, selects to play dev card, makes no selection |
| Output: `GameSession::eventDeque` | no additional events are queued/inserted, a `ProductionEvent` is inserted, `DiscardEvent`->`PlacementEvent`->`RobberyEvent` are inserted, a `FreePlayEvent` is queued, an `InitiateTradeEvent` is queued, `DiceRollEvent` is finished  |
| Output: `GameTableView` | `displayDiceRoll(Color color, int rolledNum)` is called, `refresh()` is called, `displayActionOptions()` is called, `displayWinner()` is called, no change to view  |

**Step 4: Each choice**
|              | Input | Actions/Outcomes | Expected output | Implemented? |
|--------------|-------|-----------------|-----------------|--------------|
| Test Case 1  | `handledEvent`: `FreePlayEvent` | player action: selects to `rollDice()` and rolls non-7 | `GameTableView::displayDiceRoll(Color color, int rolledNum)` is called as is `GameTableView::refresh()`, `GameSession::eventDeque`: a `DiceRollEvent` is inserted, a `ProductionEvent` is inserted, a `FreePlayEvent` is queued and the `DiceRollEvent` is finished | :x: |
| Test Case 2  | `handledEvent`: `FreePlayEvent` | player action: selects to `rollDice()` and rolls 7 | `GameTableView::displayDiceRoll(Color color, int rolledNum)` is called as is `GameTableView::refresh()`, `GameSession::eventDeque`: a `DiceRollEvent` is inserted and then handled, a `FreePlayEvent` is queued, `DiscardEvent`->`PlacementEvent`->`RobberyEvent` are inserted | :x: |
| Test Case 3  | `handledEvent`: `FreePlayEvent` | player action: selects to trade | `GameTableView`: no change, `GameSession::eventDeque`: a `InitiateTradeEvent` is queued, a `FreePlayEvent` is queued | :x: |
| Test Case 4  | `handledEvent`: `FreePlayEvent` | player action: selects to play dev card | `GameTableView`: no change, `GameSession::eventDeque`: a `DevelopmentEvent` is queued, a `FreePlayEvent` is queued | :x: |
| Test Case 5  | `handledEvent`: `FreePlayEvent` | player action: selects to purchase | `GameTableView`: no change, `GameSession::eventDeque`: a `PurchaseEvent` is queued, a `FreePlayEvent` is queued | :x: |
| Test Case 6  | `handledEvent`: `DiceRollEvent` | player action: `rollDice()` produces non-7 | `GameTableView::displayDiceRoll(Color color, int rolledNum)` is called as is `GameTableView::refresh()`, `GameSession::eventDeque`: a `ProductionEvent` is inserted and the `DiceRollEvent` is finished | :x: |
| Test Case 7  | `handledEvent`: `DiceRollEvent` | player action: `rollDice()` produces 7 | `GameTableView::displayDiceRoll(Color color, int rolledNum)` is called as is `GameTableView::refresh()`, `GameSession::eventDeque`: `DiscardEvent`->`PlacementEvent`->`RobberyEvent` are inserted and the `DiceRollEvent` is finished | :x: |
| Test Case 8  | `handledEvent`: `ProductionEvent` | using an integer from a previous dice roll, `GameBoard::produceResourcesForToken()` is called | `GameTableView::refresh()` is called, `GameSession::eventDeque`: is unchanged | :x: |
| Test Case 9  | `handledEvent`: `WinEvent` | no player action is taken | `GameTableView::displayWinner()` is called, `GameSession::eventDeque`: is unchanged | :x: |


### Method under test: `update()`

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `GameSession::eventDeque` head: `PlacementEvent` | `updateWithoutEvent` is called, `GameSession::peekCurrentEvent()` is called, `shouldHandleEvent()` is called | :x: |
| Test Case 2  | `GameSession::eventDeque` head: `FreePlayEvent` | `updateWithoutEvent` is called, `GameSession::peekCurrentEvent()` is called, `shouldHandleEvent()` is called, `declareHandlingEvent()` is called, `handleEvent` is set to `FreePlayEvent`, `startHandlingEvent()` is called | :x: |