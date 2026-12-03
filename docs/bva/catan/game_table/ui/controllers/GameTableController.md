# Class GameTableController extends GameController

Classpath: catan.game_table.ui.controllers.GameTableController

### `public GameTableController(GameTableView gameTableView, GameSession gameSession)`
The constructor take the corresponding Model and View for the game table, in this case the `GameTableView` and `
GameSession`, and assigns them to local private fields so that the event driven methods can access their relevant 
data to modify the Game Table and update its display. 

### `protected void updateWithoutEvent()`

### `protected boolean shouldHandleEvent(Event event)`
The method returns true if the passed in `event` should be handled in the domain of the `GameTableController`. 
As this class oversees the general state of the board during non-action specific play (ie trade or development/building), 
the events it handles and that this method returns true for are `FreePlayEvent`, `DiceRollEvent`, or `ProductionEvent`. 
For all other event types, the method should return false.

### `protected void startHandlingEvent()`
Given the `handledEvent`, queues appropriate events to correspond to players actions. For example, a 
`FreePlayEvent` might be the `handledEvent` and a player has also selected to roll dice, so a `DiceRollEvent`
is queue. While `FreePlayEvent` is active, `GameTableController` oversees the insertion and completion of
the dice and production related events. However, for example, a 7 is rolled and the `RobberyEvent` is triggered,
`GameTableController` should toggle its view and cede control to the relevant controllers for the events not 
in its domain and should only regain control after the events are handled.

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

### Method under test: `shouldHandleEvent(Event event)`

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
| Input | `GameTableController` domain events, `DiscardController` domain event, `PlacementController` domain event, `RobberyController` domain event |
| Output | True, False |

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | `FreePlayEvent` | true | :x: |
| Test Case 2  | `DiceRollEvent` | true | :x: |
| Test Case 3  | `ProductionEvent` | true | :x: |
| Test Case 4  | `PlacementEvent` | false | :x: |
| Test Case 5  | `RobberyEvent` | false | :x: |
| Test Case 6  | `ProposeTradeEvent` | false | :x: |


