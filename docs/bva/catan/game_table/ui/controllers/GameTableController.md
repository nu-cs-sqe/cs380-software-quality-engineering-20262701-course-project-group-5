# Class GameTableController

Classpath: catan.game_table.ui.controllers.GameTableController

### `public GameTableController(playes: Set<PlayerData>, board : GameBoard, dice : Dice, bank : Bank)`

### `public void update()`

### `private void updateView()`

### `public GamePhase getGamePhase()`
Accessor for the `gamePhase` field.

### `public Color getActivePlayerColor()`
Calls `Color:getColor` on the `PlayerData` for the `activePlayer`.

### `public boolean isTradingOpen()`
Checks if trade is open through calling `TradeTurnContext:isTradeOpen()` on the `turnContext` field of `GameTableController`'s `bankTradeHelper` field.

### `private void routeUserInput()`

### `private void startNewPlayerTurn()`

### `private void startCurrentPlayerDiceRoll()`

### `private void startCurrentPlayerAction()`

### `private void startCurrentPlayerPlacementTurn()`

### `private void startCurrentPlayerGameTurn()`

### `private void endCurrentPlayerTurn()`


