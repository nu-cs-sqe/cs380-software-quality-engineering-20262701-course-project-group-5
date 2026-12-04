# Interface TradeTurnContext

Classpath: `catan.game_table.domain.trade.TradeTurnContext`

## `public interface TradeTurnContext`

`GameSetup` supplies the same `TradeTurnContext` instance to `PlayerTradeHelper` and `BankTradeHelper`. Each query reads `GameSession.peekCurrentEvent()` and delegates to the current event if it implements `TradeTurnContext`. The trade events provide the active player's color and report that trading is open. During `ConsiderPlayerTradeEvent`, the recipient can respond while the active player keeps their turn.

### `public Color getActivePlayerColor()`

Returns the active player's color from the current event. The shared context returns `Color.NONE` when the current event supplies no trade context.

### `public boolean isTradingOpen()`

Returns whether the current event permits trading. The shared context returns `false` when the current event supplies no trade context.

## Boundary-Value Analysis

Test the shared context where it is created in `GameSetup`. The trade helper tests can continue to stub the interface.
This test covers the handoff between players.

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

| ID  | State and action                                                                                                                                                        | Expected output                                                                     | Implemented? |
|-----|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------|--------------|
| TC1 | Use one shared context. Query both methods during the response to Red's offer, after advancing to the dice roll, and after advancing to the trade event on Blue's turn. | The same instance returns `(RED, true)`, then `(NONE, false)`, then `(BLUE, true)`. | :x:          |
