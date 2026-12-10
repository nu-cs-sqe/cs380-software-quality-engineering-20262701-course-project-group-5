# Class WinController

Classpath: `catan.game_table.ui.controllers.WinController`

## `public class WinController extends GameController`

`WinController` checks whether the active player has won and ends the match when they have. `Main` registers it as an observer and event handler of the shared `GameSession` before the game starts.

### `WinCheckEvent`

`WinCheckEvent` has no fields. After an action that can change victory points, the gameplay controller that handled the action inserts a `WinCheckEvent` with `GameSession.insertFollowupEvents(...)` before finishing its current event. When `WinCheckEvent` becomes current, `GameSession` notifies `WinController`, which handles it just as `PlacementController` handles `PlacementEvent`. This puts the check after the score update and before queued play resumes.

For example, `PlacementController` inserts a check after placing a piece and updating any affected award. `PurchaseController` inserts one after the player draws a Victory Point card. `DevelopmentController` inserts one when the player asks to declare victory, leaving the cards in their hand for `WinController` to count. `GameTableController` queues a check at the start of each regular turn, ahead of the dice roll, so a player who gained points on another turn can win on their own turn.

### `public WinController(GameSession gameSession, WinView view)`

Uses the shared session to read match state and stop the game. `WinView.showWinner(Color winner, int victoryPointCards)` displays the winner and any Victory Point cards revealed at the end of the match.

### `protected boolean canHandleEventType(Event event)`

Return `true` for `WinCheckEvent` and `false` for other events.

### `protected void startHandlingEvent()`

1. During regular play, read the active player with `GameSession.getCurrentPlayerColor()` and `getPlayerWithColor(...)`. Add their recorded victory points to the number of Victory Point cards they still hold, including cards bought this turn. Count each point once. This check needs a read-only count of the player's Victory Point cards.
2. During setup or when the active player's total is below `Constants.VICTORY_POINT_THRESHOLD` (10), call `finishHandlingEvent()` so the session advances. Keep the cards hidden.
3. At 10 or more, capture the winner's color and their card count, clear `handledEvent`, call `GameSession.stopGame()`, and show the result once. Stopping the session ends the current check and prevents pending events from starting. This path skips `finishHandlingEvent()`, which would advance the queue.