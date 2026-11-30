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

### `private void routeUserInput()`

### `private void startNewPlayerTurn()`

### `private void startCurrentPlayerDiceRoll()`

### `private void startCurrentPlayerAction()`

### `private void startCurrentPlayerPlacementTurn()`

### `private void startCurrentPlayerGameTurn()`

### `private void endCurrentPlayerTurn()`


