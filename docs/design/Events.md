# Event Concept Documentation

This doc contains example use cases for events and how controllers will interact with events, as well as what data the
event object need to contain.

## Event Use Cases

The following are examples of game logic flow using events and controllers. A given Controller handles an event,
interacting with View and/or domain-level classes, in between starting the event and finishing an event. Domain-level
classes will also update their observers during an event, but the event cannot be interrupted.

- QUEUES = [1 2 3] ——> [1 2 3 X]
- INSERTS = [1 2 3] ——> [X 1 2 3]

### Beginning of a Player's Turn

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES DiceRollEvent, FreePlayEvent
- GameTableController BEGINS DiceRollEvent
- CASE 1
  - GameTableController INSERTS ProductionEvent
  - GameTableController FINISHES DiceRollEvent
  - GameTableController STARTS ProductionEvent
  - GameTableController FINISHES ProductionEvent
- CASE 2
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
- CASE 1
  - TradeController FINISHES InitiateTradeEvent
- CASE 2
    - TradeController INSERTS ConsiderPlayerTradeEvent
  - TradeController FINISHES InitiateTradeEvent
    - TradeController STARTS ConsiderPlayerTradeEvent
  - TradeController INSERTS InitiateTradeEvent
    - TradeController FINISHES ConsiderPlayerTradeEvent
  - TradeController STARTS InitiateTradeEvent
  - TradeController INSERTS FinalizePlayerTradeEvent
  - TradeController FINISHES InitiateTradeEvent
  - GameTableController STARTS FinalizePlayerTradeEvent
  - GameTableController FINISHES FinalizePlayerTradeEvent
- CASE 3
  - TradeController INSERTS ConsiderPlayerTradeEvent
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
- CASE 1
  - Nothing
- CASE 2
  - PlacementController INSERTS WinEvent
- PlacementController FINISHES PlacementEvent
- CASE 1
  - GameTableController STARTS FreePlayEvent
- CASE 2
  - GameTableController STARTS WinEvent

### Buying a Development Card

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES PurchaseEvent, FreePlayEvent
- PurchaseController STARTS PurchaseEvent
- PurchaseController FINISHES PurchaseEvent
- GameTableController STARTS FreePlayEvent

### Playing a Development Card

- (GameTableController is handling FreePlayEvent)
- GameTableController QUEUES DevelopmentEvent, FreePlayEvent
- DevelopmentController STARTS DevelopmentEvent
- CASE 1 (victory point cards)
  - DevelopmentController INSERTS WinEvent
  - DevelopmentController FINISHES DevelopmentEvent
  - GameTableController STARTS WinEvent
- CASE 2 (road building card)
  - DevelopmentController INSERTS PlacementEvent, PlacementEvent
  - DevelopmentController FINISHES DevelopmentEvent
  - PlacementController STARTS PlacementEvent
  - CASE 1
    - Nothing
  - CASE 2
    - PlacementController INSERTS WinEvent
  - PlacementController FINISHES PlacementEvent
    - PlacementController STARTS PlacementEvent
  - CASE 1
    - Nothing
  - CASE 2
    - PlacementController INSERTS WinEvent
  - PlacementController FINISHES PlacementEvent
  - CASE 1
    - GameTableController STARTS FreePlayEvent
  - CASE 2
    - GameTableController STARTS WinEvent
- CASE 3 (knight card)
  - CASE 1
    - DevelopmentController INSERTS PlacementEvent, RobberyEvent
    - DevelopmentController FINISHES DevelopmentEvent
    - PlacementController STARTS PlacementEvent
    - PlacementController FINISHES PlacementEvent
    - RobberyController STARTS RobberyEvent
    - RobberyController FINISHES RobberyEvent
    - GameTableController STARTS FreePlayEvent
  - CASE 2
    - DevelopmentController INSERTS WinEvent
    - DevelopmentController FINISHES DevelopmentEvent
    - GameTableController STARTS WinEvent
- CASE 4 (year of plenty)
  - DevelopmentController FINISHES DevelopmentEvent
  - GameTableController STARTS FreePlayEvent
- CASE 5 (monopoly)
  - DevelopmentController FINISHES DevelopmentEvent
  - GameTableController STARTS FreePlayEvent

## Event Types

The following is a list of needed event types, namely subclasses of Event.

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

Needs:
- color of player doing the stealing

### PurchaseEvent

Needs:
- item being purchased
- resources being spent
- color of purchasing player

### PlacementEvent

Needs:
- piece to place
- color of placing player

### InitiateTradeEvent

Needs:
- color of active player

### ConsiderPlayerTradeEvent

Needs:
- selected `TradeOffer` (the proposer is the active player and the recipient responds)

### FinalizePlayerTradeEvent

Needs:
- color of active player
- selected `TradeOffer`

### DevelopmentEvent

Needs:
- color of player
- type of development card

### WinEvent

Needs:

- color of winning player

## Trade context

`InitiateTradeEvent`, `ConsiderPlayerTradeEvent`, and `FinalizePlayerTradeEvent` implement `TradeTurnContext`. They return the active player's color from `getActivePlayerColor()` and `true` from `isTradingOpen()`. `GameSetup` supplies both trade helpers with a shared context that checks the current event. If the event supplies no trade context, the shared context returns `Color.NONE` and `false`.
