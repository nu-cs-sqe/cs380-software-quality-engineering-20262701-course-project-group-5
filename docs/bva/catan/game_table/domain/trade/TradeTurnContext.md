# Interface TradeTurnContext

Classpath: `catan.game_table.domain.trade.TradeTurnContext`

## `public interface TradeTurnContext`

`GameSetup` supplies the same `TradeTurnContext` instance to `PlayerTradeHelper` and `BankTradeHelper`. Each query reads `GameSession.peekCurrentEvent()` and delegates to the current event if it implements `TradeTurnContext`. The trade events provide the active player's color and report that trading is open. During `ConsiderPlayerTradeEvent`, the recipient can respond while the active player keeps their turn.

### `public Color getActivePlayerColor()`

Returns the active player's color from the current event. The shared context returns `Color.NONE` when the current event supplies no trade context.

### `public boolean isTradingOpen()`

Returns whether the current event permits trading. The shared context returns `false` when the current event supplies no trade context.

## Boundary-Value Analysis

Call both methods on the same `TradeTurnContext` instance that `GameSetup` passes to `PlayerTradeHelper` and `BankTradeHelper`. This case checks how that instance answers as the current event changes during the handoff between players. The trade helper tests can continue to stub the interface.

**Step 1: Inputs / outputs**

| Inputs                                                                 | Outputs                                               |
|------------------------------------------------------------------------|-------------------------------------------------------|
| The current event and the active player's color supplied by that event | The active player's color and whether trading is open |

**Step 2: Data types**

| Variable      | Type    |
|---------------|---------|
| Current event | Cases   |
| Active player | `Color` |
| Trading open  | Boolean |

**Step 3: Concrete values**

| Current event                                                  | Active player from the context | Trading open |
|----------------------------------------------------------------|--------------------------------|--------------|
| `ConsiderPlayerTradeEvent` with Blue responding to Red's offer | `Color.RED`                    | `true`       |
| `DiceRollEvent`, which supplies no trade context               | `Color.NONE`                   | `false`      |
| `InitiateTradeEvent` on Blue's turn                            | `Color.BLUE`                   | `true`       |

**Step 4: Each choice**

| ID  | Methods under test                          | State and action                                                                                                        | Expected output                                                                     | Implemented? |
|-----|---------------------------------------------|-------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|--------------|
| TC1 | `getActivePlayerColor()`, `isTradingOpen()` | Query both methods while Blue responds to Red's offer, during the dice roll, and during the trade event on Blue's turn. | The same instance returns `(RED, true)`, then `(NONE, false)`, then `(BLUE, true)`. | :x:          |
