# Class GameTableController implements Observer

Classpath: catan.game_table.ui.controllers.GameTableController

### `public GameTableController(GameTableView gameTableView, GameSession gameSession, TradeController tradeController, RobberyController robberyController, DiscardController discardController)`
The constructor take the corresponding Model and View, along with the other Controllers that GameSession can toggle between to create a GameTableController class that can oversee the board of Catan during general gameplay and pass responsibilities off to the other controllers when GameSession deems necessary.

### `public void open()`
When the users begin the game, `open()` is called to populate the `gameTableView` with `updatedDisplay()` so users can see the game table and begin playing.

### `public void close()`

### `public void update()`


### `private void onReady()`

### `private void onRoll()`

### `private void onHexSelected(Hex hex)`

### `private void onOpenTrade()`
`GameTableController` shifts control over to `TradeController` by calling `TradeController:open()` and `GameTableController:update()` to populate the new view.

### `private void onCloseTrade()`
When a player has concluded trade, `TradeController:onClose()` and then `GameTableController:update()` are called to close out the trade pop-up and update the view for the player.

### `private void onBuyDevelopment()`

### `private void onPlayDevelopment(Development card)`

### `private void onChooseYearOfPlenty(List<ResourceStack> cards)`

### `private void onChooseMonopoly(Class<? extends ResourceStack> type)`

### `private void onEndTurn()`

### `private void onPlayAgain()`


