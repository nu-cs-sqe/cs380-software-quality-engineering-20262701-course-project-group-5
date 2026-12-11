# Event Concept Documentation

This doc contains example use cases for events and how controllers will interact with events, as well as what data the
event object need to contain.

## Event Use Cases

The following are examples of game logic flow using events and controllers. A given Controller handles an event,
interacting with View and/or domain-level classes, in between starting the event and finishing an event. Domain-level
classes will also update their observers during an event, but the event cannot be interrupted.

Queuing vs Inserting (where 0 is the current event):
- QUEUES = [0 1 2 3] ——> [0 1 2 3 X]
- INSERTS = [0 1 2 3] ——> [0 X 1 2 3]

### Checking for a Win

- After a score-affecting action or a request to declare victory, the gameplay controller INSERTS `WinCheckEvent` before finishing its current event.
- When `WinCheckEvent` becomes current, `WinController` checks the active player's total, including Victory Point cards they hold.
- Below 10 points, `WinController` FINISHES `WinCheckEvent` so the next queued event can start.
- At 10 or more points, `WinController` calls `GameSession.stopGame()` and shows the winner. Pending events stay unstarted.

### Beginning of a Player's Turn

- (GameTableController is handling FreePlayEvent)
- After changing the active player, GameTableController QUEUES WinCheckEvent, DiceRollEvent, FreePlayEvent
- GameTableController FINISHES FreePlayEvent
- WinController handles WinCheckEvent. Continue below if the game is still running.
- GameTableController BEGINS DiceRollEvent
- **CASE 1**
  - GameTableController INSERTS ProductionEvent
  - GameTableController FINISHES DiceRollEvent
  - GameTableController STARTS ProductionEvent
  - GameTableController FINISHES ProductionEvent
- **CASE 2**
  - GameTableController INSERTS DiscardEvent, PlacementEvent, RobberyEvent
  - DiscardController STARTS DiscardEvent
  - DiscardController FINISHES DiscardEvent
  - PlacementController HANDLES PlacementEvent
  - PlacementController FINISHES PlacementEvent
  - RobberyController STARTS RobberyEvent
  - RobberyController FINISHES RobberyEvent
- GameTableController STARTS FreePlayEvent

### Inter-Player Trading

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES InitiateTradeEvent, FreePlayEvent
- GameTableController FINISHES FreePlayEvent
- [ Marker 1 ]
- TradeController STARTS InitiateTradeEvent
- **CASE 1**
  - TradeController FINISHES InitiateTradeEvent
- **CASE 2**
  - TradeController INSERTS ConsiderTradeEvent
  - TradeController FINISHES InitiateTradeEvent
  - TradeController STARTS ConsiderTradeEvent
  - TradeController INSERTS InitiateTradeEvent
  - TradeController FINISHES ConsiderTradeEvent
  - TradeController STARTS InitiateTradeEvent
  - TradeController INSERTS FinalizePlayerTradeEvent
  - TradeController FINISHES InitiateTradeEvent
  - TradeController STARTS FinalizePlayerTradeEvent
  - TradeController FINISHES FinalizePlayerTradeEvent
- **CASE 3**
  - TradeController INSERTS ConsiderTradeEvent
  - TradeController FINISHES InitiateTradeEvent
  - TradeController STARTS ConsiderPlayerTradeEvent
  - TradeController INSERTS InitiateTradeEvent
  - TradeController FINISHES ConsiderPlayerTradeEvent
  - Go to [ Marker 1 ]
- GameTableController STARTS FreePlayEvent

### Bank Trading

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES InitiateTradeEvent, FreePlayEvent
- TradeController STARTS InitiateTradeEvent
- TradeController FINISHES InitiateTradeEvent
- GameTableController STARTS FreePlayEvent

### Buying and Playing a Piece

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES PurchaseEvent, FreePlayEvent
- PurchaseController STARTS PurchaseEvent
- PurchaseController INSERTS PlacementEvent
- PurchaseController FINISHES PurchaseEvent
- PlacementController STARTS PlacementEvent
- After placement and any award updates, PlacementController INSERTS WinCheckEvent if victory points could have changed.
- PlacementController FINISHES PlacementEvent
- WinController handles WinCheckEvent if one was inserted.
- If the game is still running, GameTableController STARTS FreePlayEvent.

### Buying a Development Card

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES PurchaseEvent, FreePlayEvent
- PurchaseController STARTS PurchaseEvent
- After adding a newly drawn Victory Point card to the player's hand, PurchaseController INSERTS WinCheckEvent.
- PurchaseController FINISHES PurchaseEvent
- WinController handles WinCheckEvent if one was inserted.
- If the game is still running, GameTableController STARTS FreePlayEvent.

### Playing a Development Card

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES DevelopmentEvent, FreePlayEvent
- DevelopmentController STARTS DevelopmentEvent
- **CASE 1** (victory point cards)
  - DevelopmentController INSERTS WinCheckEvent when the player asks to declare victory.
  - DevelopmentController FINISHES DevelopmentEvent
  - WinController handles WinCheckEvent.
  - If the game is still running, GameTableController STARTS FreePlayEvent.
- **CASE 2** (road building card)
  - DevelopmentController INSERTS PlacementEvent, PlacementEvent
  - DevelopmentController FINISHES DevelopmentEvent
  - For each road, PlacementController handles PlacementEvent and updates Longest Road. It INSERTS WinCheckEvent before finishing PlacementEvent.
  - After each placement, WinController handles WinCheckEvent before the next queued event can start.
  - If the game is still running after both placements, GameTableController STARTS FreePlayEvent.
- **CASE 3** (knight card)

> Note: This case will not be used for this Catan implementation.
  - DevelopmentController INSERTS WinCheckEvent, PlacementEvent, RobberyEvent
  - DevelopmentController FINISHES DevelopmentEvent
  - WinController STARTS WinCheckEvent
  - **CASE 1**
    - WinController FINISHES WinCheckEvent
    - PlacementController STARTS PlacementEvent
    - PlacementController FINISHES PlacementEvent
    - RobberyController STARTS RobberyEvent
    - RobberyController FINISHES RobberyEvent
    - GameTableController STARTS FreePlayEvent
  - **CASE 2**
    - WinController stops the game
- **CASE 4** (year of plenty)
  - DevelopmentController FINISHES DevelopmentEvent
  - GameTableController STARTS FreePlayEvent
- **CASE 5** (monopoly)
  - DevelopmentController FINISHES DevelopmentEvent
  - GameTableController STARTS FreePlayEvent

## Event Types

The following is a list of needed event types, namely subclasses of Event.

### StartGameEvent

Needs: N/A

### FreePlayEvent

Needs:
- color of active player

### DiceRollEvent

Needs:
- color of rolling player

### ProductionEvent

Needs:
- number of token to produce resources

### DiscardEvent

Needs: N/A

### RobberyEvent

> Note: This event will not be used for this Catan implementation.

Needs:
- color of player doing the stealing

### PurchaseEvent

Needs:
- color of purchasing player

### PlacementEvent

Needs:
- piece to place
- color of placing player

### InitiateTradeEvent

Needs:
- whether trading is open or not
- color of proposing player
- optional offered and requested resources

### ConsiderPlayerTradeEvent

Needs:
- whether trading is open or not
- color of proposing player
- offered and requested resources / selected `TradeOffer` (the proposer is the active player and the recipient responds)

### FinalizePlayerTradeEvent

Needs:
- whether trading is open or not
- color of proposing player
- color of accepting player
- offered and requested resources / selected `TradeOffer`

### DevelopmentEvent

Needs:
- color of player
- type of development card

### WinCheckEvent

Needs: N/A
