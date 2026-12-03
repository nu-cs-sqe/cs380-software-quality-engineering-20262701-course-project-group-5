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


