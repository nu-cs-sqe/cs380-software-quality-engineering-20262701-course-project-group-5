# Class TradeController

Classpath: `catan.game_table.ui.controllers.TradeController`

## `public class TradeController`

`TradeController` extends `GameController` and handles trade events. `GameTableController` starts the trade workflow from free play and hosts the overlay. `TradeController` uses `GameSession` to schedule and complete events, and calls `PlayerTradeHelper` and `BankTradeHelper` directly. The helpers validate trades and update offers and inventories.

The active player submits an offer and returns to the overview. When that player selects **Request Response**, `TradeController` schedules a `ConsiderTradeEvent` for the selected offer and shows it once the recipient confirms **Ready**. Acceptance records agreement and returns the overview to the active player. Clicking **Finalize** schedules a `ConductTradeEvent`, which `TradeController` handles by asking `PlayerTradeHelper` to transfer the resources.

`TradeController` tracks the current screen and selected offer, uses the confirmed viewer as the actor, and retires a screen's actions when that screen is replaced or closed. If a helper rejects a trade with `InvalidTradeException`, the controller shows an error in `TradeView` and keeps the current screen open while it remains valid. Closing the trade workflow completes its current event so free play can resume.

### Trade events

| Event                | What it does                                                                                                                                                                                                          |
|----------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `ProposeTradeEvent`  | Opens the active player's trade overview. The player can make an offer, trade with the bank, or act on an existing offer. After the recipient responds, a new `ProposeTradeEvent` returns the panel to this overview. |
| `ConsiderTradeEvent` | Carries the selected `TradeOffer`. It starts when the active player clicks **Request Response**. The recipient confirms **Ready**, then accepts, declines, or counters. The active player keeps their turn.           |
| `ConductTradeEvent`  | Carries the selected `TradeOffer` and the active player's color. It starts when the active player clicks **Finalize**. `TradeController` calls `PlayerTradeHelper` to complete the exchange.                          |
| `FreePlayEvent`      | Lets the active player take regular turn actions. It waits in the queue while Trade is open and resumes when the player closes the panel. `GameTableController` handles it.                                           |

### `public TradeController(GameSession gameSession, TradeView view, PlayerTradeHelper playerTradeHelper, BankTradeHelper bankTradeHelper)`

### `protected boolean canHandleEventType(Event event)`

Return true for `ProposeTradeEvent`, `ConsiderTradeEvent`, and `ConductTradeEvent`.

### `protected void startHandlingEvent()`

For `ProposeTradeEvent`, open the active player's trade overview. For `ConsiderTradeEvent`, show the selected offer after its recipient confirms **Ready**. For `ConductTradeEvent`, call `PlayerTradeHelper.conductTrade(actor, offer)` with the event's actor and offer. If it throws `InvalidTradeException`, show an error. If trading remains open, insert `ProposeTradeEvent` for the active player before finishing `ConductTradeEvent`.

### `public Color requiredViewer()`

Return the active player's color for the overview, proposal form, and bank form during `ProposeTradeEvent`. Return the offer's recipient during `ConsiderTradeEvent` while the offer is still pending. Return `Color.NONE` when trading has ended or there is no trade screen to show.

### `public Node render(Color viewer)`

Return an empty node when there is no required viewer. If `viewer` differs from `requiredViewer()`, show the **Ready** handoff prompt and hide trade details. Once the viewer is confirmed, render the current screen through `TradeView`.

Read the overview's offers from `PlayerTradeHelper.getActiveTradeOffers()` and show those involving the active player. Each row uses its existing `TradeOffer` instance. Show **Request Response** for unanswered outgoing offers and **Finalize** for offers that `PlayerTradeHelper.canFinalizeTrade(...)` allows the active player to finalize. The response screen shows the event's pending offer and its response controls. Enable each form's **Submit** action only when the relevant trade helper approves the terms.

### `private void onOpenProposal()`

Open the active player's proposal form from the overview during the same `ProposeTradeEvent`. Enable **Submit** when `PlayerTradeHelper.canProposeTrade(...)` approves the draft.

### `private void onPropose(Color receiver, List<ResourceStack> give, List<ResourceStack> receive)`

Construct `new TradeOffer(actor, receiver, receive, give)` using the confirmed active player as `actor`. Call `PlayerTradeHelper.proposeTrade(actor, offer)`. On success, show the pending offer in the overview during the same `ProposeTradeEvent`.

### `private void onRequestResponse(TradeOffer offer)`

Check that the selected offer is still active, unanswered, and from the active player. Insert a `ConsiderTradeEvent` carrying that offer before finishing `ProposeTradeEvent`. If the offer is unavailable or ineligible, show an error and keep the overview open.

### `private void onAccept()`

Call `PlayerTradeHelper.acceptTrade(actor, offer)` using the confirmed recipient and the offer from `ConsiderTradeEvent`. On success, insert `ProposeTradeEvent` for the active player before finishing `ConsiderTradeEvent`. The accepted offer appears in the active player's overview for a separate **Finalize** action.

### `private void onDecline()`

Call `PlayerTradeHelper.refuseTrade(actor, offer)` using the confirmed recipient and the offer from `ConsiderTradeEvent`. On success, insert `ProposeTradeEvent` for the active player before finishing `ConsiderTradeEvent`. The removed offer no longer appears in the overview.

### `private void onCounter(List<ResourceStack> give, List<ResourceStack> receive)`

Read the original offer from `ConsiderTradeEvent`. Construct `new TradeOffer(actor, original.getProposer(), receive, give)` using the confirmed recipient as `actor`. Call `PlayerTradeHelper.counterTrade(actor, original, counter)`. On success, insert `ProposeTradeEvent` for the active player before finishing `ConsiderTradeEvent`. The overview shows the counteroffer in place of the original.

### `private void onFinalize(TradeOffer offer)`

Check `PlayerTradeHelper.canFinalizeTrade(actor, offer)` for the confirmed active player and selected offer. If allowed, insert `ConductTradeEvent(actor, offer)` before finishing `ProposeTradeEvent`. If the check fails, show an error and keep the overview open.

### `private void onOpenBankTrade()`

Open the bank trade form for the active player during the same `ProposeTradeEvent`. Use `BankTradeHelper.canTradeWithBank(...)` to determine whether to enable **Submit**.

### `private void onBankTrade(ResourceStack give, ResourceStack receive)`

Call `BankTradeHelper.tradeWithBank(actor, give, receive)` using the confirmed active player. On success, return to the overview during the same `ProposeTradeEvent`.

### `private void onClose()`

Clear the controller's screen and selected offer, then call the inherited `finishHandlingEvent()` so the queued `FreePlayEvent` can resume. Outstanding offers remain available if the player reopens trading on the same turn.

## Boundary-Value Analysis

Combines cases and uses parameterized tests for repeated setups.

**Step 1: Inputs / outputs**

| Inputs                                                                                                  | Outputs                                                                                                              |
|---------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------|
| Current event, trading availability, current screen, active player, confirmed viewer, and active offers | Whether the controller handles the event, required viewer, and rendered screen and actions                           |
| View action, selected `TradeOffer`, recipient and resource terms as applicable, and helper results      | Helper command and its arguments, screen or error shown, and any follow-up event inserted or current event completed |

**Step 2: Data types**

| Variable                                              | Type                                                                                                |
|-------------------------------------------------------|-----------------------------------------------------------------------------------------------------|
| Current event, screen, and view action                | Cases                                                                                               |
| Trading availability and action eligibility           | Boolean                                                                                             |
| Active player, viewer, recipient, and required viewer | `Color`                                                                                             |
| Active offers                                         | `Set<TradeOffer>`, a collection                                                                     |
| Selected offer                                        | `TradeOffer` instance, present in or absent from the active set                                     |
| `give` and `receive`                                  | Two `List<ResourceStack>` values for a player trade, or two `ResourceStack` values for a bank trade |
| Helper command result                                 | Success or `InvalidTradeException`                                                                  |
| Rendered screen and available actions                 | `Node` and view actions                                                                             |
| Trade command and event transitions                   | Calls to the trade helpers and event operations                                                     |

**Step 3: Concrete values**

| Variable                                    | Values                                                                                                                                                                                                                                                                                                                    |
|---------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Current event                               | `FreePlayEvent` (handled by the table), `ProposeTradeEvent`, `ConsiderTradeEvent`, or `ConductTradeEvent`                                                                                                                                                                                                                 |
| Current screen                              | Closed, overview, proposal form, response, or bank form                                                                                                                                                                                                                                                                   |
| Active player, viewer, and recipient        | Red stays active. Red views the overview and forms, then sees only the Ready prompt before Blue confirms. Blue views the selected offer after confirming.                                                                                                                                                                 |
| Trading availability and action eligibility | Trading open or closed. A helper's eligibility check returns `true` or `false`.                                                                                                                                                                                                                                           |
| Active offers and selected offer            | Zero, one, or multiple offers. Two distinct instances can have identical terms. The selected instance may be pending, accepted, or absent while other offers remain. An incoming counteroffer replaces the original.                                                                                                      |
| View action                                 | Open the proposal or bank form, submit terms, request a response, accept, decline, counter, finalize, close, or invoke a retired action.                                                                                                                                                                                  |
| `give` and `receive`                        | For example, Red gives `[1 brick, 1 lumber]` for `[1 ore]`, or selects `4 brick` for `1 ore` in the bank form. Counter terms are from Blue's perspective.                                                                                                                                                                 |
| Helper command result                       | The command succeeds, or the helper rejects a previously available action with `InvalidTradeException`.                                                                                                                                                                                                                   |
| Required viewer and rendered screen         | `Color.NONE` and no trade actions when closed, Red's overview or form, a Ready prompt with no offer details, or Blue's response screen. An unavailable action is hidden or disabled as specified.                                                                                                                         |
| Trade command                               | Propose, accept, refuse, counter, conduct, or trade with the bank. Check the actor, exact offer instance, and terms where applicable. A disabled or retired action sends no command.                                                                                                                                      |
| Event transition                            | Request Response inserts `ConsiderTradeEvent`. A successful response inserts `ProposeTradeEvent` for Red. Finalize inserts `ConductTradeEvent`. Each follow-up is inserted before the current event completes. Bank trades stay within `ProposeTradeEvent`, and closing the panel lets the queued `FreePlayEvent` resume. |

**Step 4: Each choice**

| ID   | Methods under test                                                                  | State and action                                                                                                                                                               | Expected output                                                                                                                                                                                                                                                                                                                                                                      | Implemented? |
|------|-------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| TC1  | `open()`, `requiredViewer()`, `render()`                                            | Trading is closed. Attempt to open and render for Red.                                                                                                                         | No refresh, `Color.NONE`, and an empty node with no trade actions.                                                                                                                                                                                                                                                                                                                   | :x:          |
| TC2  | `open()`, `requiredViewer()`, `render()`, `onOpenProposal()`, `onPropose()`         | Open with zero offers. Red opens the proposal form and offers Blue `[1 brick, 1 lumber]` for `[1 ore]`. The model registers it.                                                | The empty overview and the proposal form require Red. Opening the form refreshes the overlay. Submission sends one proposal with Red as proposer, Blue as receiver, and the two lists in the correct roles. Refreshes the table and shows the one pending offer.                                                                                                                     | :x:          |
| TC3  | `requiredViewer()`, `render()`, `onRequestResponse()`, `onAccept()`, `onFinalize()` | Two pending Red-to-Blue offers have identical terms and IDs `41` and `42`. Red requests a response to `42`. Render first for Red, then Blue. Blue accepts, then Red finalizes. | Both overview rows use their own IDs. The controller refreshes for the handoff, shows Red only the prompt for Blue, and shows Blue only offer `42` with response actions. Sends accept for Blue and `42` and refreshes the table and overview for Red. Only the accepted row has Finalize. Clicking it submits finalize for Red and `42` and refreshes the table and overview again. | :x:          |
| TC4  | `render()`, `onRequestResponse()`                                                   | Red clicks a response action captured on an overview. Before the click, the selected offer either disappeared while two others remained, or was accepted.                      | Each variant shows a trade error, keeps the overview for Red, and submits no trade command.                                                                                                                                                                                                                                                                                          | :x:          |
| TC5  | `render()`, `onDecline()`                                                           | Blue declines Red's only pending offer, `42`.                                                                                                                                  | Sends refusal for Blue and `42`. Refreshes the table and the empty overview for Red.                                                                                                                                                                                                                                                                                                 | :x:          |
| TC6  | `render()`, `onCounter()`, `onFinalize()`                                           | Blue counters `42`, giving `[1 ore]` for `[2 brick, 1 lumber]`. The model replaces it with pending counteroffer `57`. Red clicks Finalize.                                     | Sends `42` and a counteroffer from Blue to Red with the lists in the correct roles. Refreshes the table and overview, where `57` has a Finalize action. Sends finalize for Red and `57` directly, then refreshes the table and overview on success.                                                                                                                                  | :x:          |
| TC7  | `requiredViewer()`, `render()`, `onAccept()`                                        | Blue's response screen is rendered for `42`. The offer expires before Blue clicks Accept, and the model rejects the command. Trading stays open.                               | Shows a trade error. The next render clears the selection and shows the current overview for Red.                                                                                                                                                                                                                                                                                    | :x:          |
| TC8  | `requiredViewer()`, `render()`, `onOpenBankTrade()`, `onBankTrade()`                | Red opens the bank form and submits `4 brick` for `1 ore`. The model accepts.                                                                                                  | Refreshes the overlay to show the bank form for Red. Submits Red, brick as give, and ore as receive. Refreshes the table and overview.                                                                                                                                                                                                                                               | :x:          |
| TC9  | `render()`, `onBankTrade()`                                                         | Red submits `3 brick` for `1 ore`. The model rejects it.                                                                                                                       | Forwards the stacks as entered, shows a trade error, and keeps the bank form open without a success refresh.                                                                                                                                                                                                                                                                         | :x:          |
| TC10 | `requiredViewer()`, `render()`                                                      | Trading ends while the response screen is open.                                                                                                                                | Returns `Color.NONE` and renders an empty node with no trade actions.                                                                                                                                                                                                                                                                                                                | :x:          |
| TC11 | `onClose()`, `requiredViewer()`                                                     | Red closes the overview with no offer selected.                                                                                                                                | Requests overlay close and returns `Color.NONE`.                                                                                                                                                                                                                                                                                                                                     | :x:          |
| TC12 | `onClose()`, `open()`, `render()`                                                   | Blue closes a pending response. Try its old callback, then reopen on Red's turn.                                                                                               | Requests overlay close, clears the selection, and sends no command from the retired callback. Reopening shows Red's overview with the pending offer still listed.                                                                                                                                                                                                                    | :x:          |

