# Class TradeController

Classpath: `catan.game_table.ui.controllers.TradeController`

## `public class TradeController`

`TradeController` handles `TradeView` actions and renders the trade overlay. `GameTableController` opens the workflow, confirms who is viewing the table, and hosts or closes the overlay. `TradeController` receives a `TradeSession` in its constructor and uses it to read the active player, trading status, and open offers, and to submit trade commands. `GameSession` implements `TradeSession` and delegates trade rules and offer or inventory changes to `PlayerTradeHelper` and `BankTradeHelper`.

The controller tracks the current screen and the selected offer ID for a response. `TradeSession.getOpenTradeOffers(viewer)` supplies offers keyed by stable `int` IDs. When a command is submitted, `GameSession` resolves IDs against current offers and constructs any new offer from the supplied terms. An expired or replaced ID cannot select another offer. Commands use the confirmed viewer as the actor. Action handlers run through the current screen's callbacks, which are retired when the screen is replaced or closed.

After a successful trade command changes the match, `GameSession.notifyObservers()` triggers `GameTableController.update()`, which calls `renderScreen()` to refresh the table and overlay. This notification is synchronous. Before submitting, save the current screen and selection and set the controller state to the overview with no selected offer. This lets the observer-driven render show the overview and updated offers before the command returns. If the command throws `InvalidTradeException`, restore the previous screen and selection and show a trade error in `TradeView`. If the selected response offer stops being pending, the next render clears the selection and falls back to the overview while trading is open. Turn-end offer expiry belongs to `GameSession`.

Opening, closing, or handing off the panel changes the screen. `GameTableController` calls `renderScreen()` directly for those changes. Opening a proposal or bank form refreshes the trade overlay.

### `public void open()`

If `TradeSession.isTradingOpen()` is true, prepare the overview for the player returned by `getActivePlayer()` so the table can render it. If trading is closed, keep the overlay closed.

### `public Color requiredViewer()`

Return `Color.NONE` when the overlay is closed or trading has ended. Return the receiver of the current pending offer on the response screen. Return the active player's color on the overview, proposal form, or bank form, and when the selected response offer is no longer pending.

### `public Node render(Color viewer)`

Return an empty node when there is no required viewer. If `viewer` differs from `requiredViewer()`, render a handoff prompt for the required viewer without exposing trade details or handling trade actions. Once the viewer is confirmed, render the current screen through `TradeView` and handle its actions.

The overview shows current offers involving the active player, using their IDs. Show **Request Response** for unanswered outgoing offers. Show **Finalize** for accepted outgoing offers and incoming counteroffers when `TradeSession.canOfferBeFulfilled(offer)` is true. The response screen shows the selected pending offer and its response controls to the confirmed receiver.

Keep **Submit** disabled until the form has complete selections and the matching `TradeSession` check returns true. Use `canProposeTrade(actor, receiver, give, receive)` for proposals, `canCounterTrade(actor, offerId, give, receive)` for counteroffers, and `canTradeWithBank(actor, give, receive)` for bank trades. Recheck when the selections change. A disabled action sends no trade command. Submitted commands still validate against the current match state.

### `private void onOpenProposal()`

From the overview, open the proposal form for the active player and request an overlay refresh.

### `private void onPropose(Color receiver, List<ResourceStack> give, List<ResourceStack> receive)`

Call `TradeSession.proposePlayerTrade(actor, receiver, give, receive)` with the confirmed active player as `actor`. `give` contains the offered resources and `receive` contains the requested resources.

### `private void onRequestResponse(int offerId)`

Look up the selected ID in the map returned by `TradeSession.getOpenTradeOffers(viewer)`. If it identifies an unanswered offer sent by the active player, select the offer and switch to the response screen so the table can render the handoff to the receiver. If the offer is unavailable or ineligible, show a trade error and keep the overview open.

### `private void onAccept(int offerId)`

Call `TradeSession.acceptPlayerTrade(actor, offerId)` with the confirmed receiver as `actor`. The session routes to `acceptTrade()`, which records agreement. Finalization is a separate action for the active player.

### `private void onDecline(int offerId)`

Call `TradeSession.refusePlayerTrade(actor, offerId)` with the confirmed receiver as `actor`. The session routes to `refuseTrade()`, which removes the unanswered offer.

### `private void onCounter(int offerId, List<ResourceStack> give, List<ResourceStack> receive)`

Call `TradeSession.counterPlayerTrade(actor, offerId, give, receive)` with the confirmed receiver as `actor` and the original offer's ID. `give` and `receive` are from the countering player's perspective. `GameSession` constructs the counteroffer with the parties reversed and routes to `counterTrade()`, which replaces the original on success.

### `private void onFinalize(int offerId)`

Call `TradeSession.finalizePlayerTrade(actor, offerId)` with the confirmed active player as `actor`. The session routes to `conductTrade()`. The active player can finalize their accepted proposal or a counteroffer addressed to them, including one they have yet to accept.

### `private void onOpenBankTrade()`

From the overview, open the bank trade form for the active player and request an overlay refresh.

### `private void onBankTrade(ResourceStack give, ResourceStack receive)`

Call `TradeSession.tradeWithBank(actor, give, receive)` with the confirmed active player as `actor`.

### `private void onClose()`

Clear the controller's screen and selected offer. `GameTableController` removes the overlay on its screen refresh. Outstanding offers remain available if the player reopens trading on the same turn.

## Boundary-Value Analysis

Combines cases and uses parameterized tests for repeated setups.

**Step 1: Inputs / outputs**

| Inputs                                                                                                    | Outputs                                         |
|-----------------------------------------------------------------------------------------------------------|-------------------------------------------------|
| Trading open, current screen, active player, viewer, selected response offer, active offers               | Required viewer, rendered node and actions      |
| View action and its arguments (`offerId`, `receiver`, `give`, `receive`), eligibility and command results | Action availability, trade command, view update |

**Step 2: Data types**

| Variable                  | Type                                                                                                     |
|---------------------------|----------------------------------------------------------------------------------------------------------|
| Trading open              | Boolean                                                                                                  |
| Current screen            | Cases                                                                                                    |
| Active player             | `Color`                                                                                                  |
| Viewer                    | `Color`                                                                                                  |
| Selected response offer   | Cases                                                                                                    |
| Active offers             | Collection of offers keyed by ID                                                                         |
| View action               | Cases                                                                                                    |
| `offerId`                 | `int` used as a search key                                                                               |
| `receiver`                | `Color`                                                                                                  |
| `give`, `receive`         | Pair of `List<ResourceStack>` values for player trades or pair of `ResourceStack` values for bank trades |
| Model result              | Cases                                                                                                    |
| Action eligibility        | Boolean returned by a `TradeSession` query                                                               |
| Required viewer           | `Color`                                                                                                  |
| Rendered node and actions | `Node` and its view callbacks                                                                            |
| Trade command             | `TradeSession` call with the actor and the applicable offer ID, recipient, or resources                  |
| View update               | Cases                                                                                                    |

**Step 3: Concrete values**

| Variable                  | Values                                                                                                                                                                                                       |
|---------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Trading open              | `true`, `false`                                                                                                                                                                                              |
| Current screen            | Closed, overview, proposal form, response, bank form                                                                                                                                                         |
| Active player             | `Color.RED` in the test fixtures                                                                                                                                                                             |
| Viewer                    | Red for the active player's screens, Red before the handoff to Blue, Blue after the handoff                                                                                                                  |
| Selected response offer   | No selection, selected offer still pending, selected offer no longer pending                                                                                                                                 |
| Active offers             | Zero, one, or multiple offers, including two with identical terms and distinct IDs. Offer cases include unanswered outgoing, accepted outgoing, and unanswered incoming counteroffers                        |
| View action               | Open proposal, propose, request response, accept, decline, counter, finalize, open bank trade, bank trade, close, or invoke a retired callback                                                               |
| `offerId`                 | `42` matches one of two offers with identical terms, `42` is missing with two other offers still active, or `42` matches an offer that has already been accepted. `57` identifies a replacement counteroffer |
| `receiver`                | `Color.BLUE` for Red's proposal                                                                                                                                                                              |
| `give`, `receive`         | Different lists for a proposal or counteroffer, and different stacks for a bank trade. For example, `[1 brick, 1 lumber]` and `[1 ore]`, or `4 brick` and `1 ore`                                            |
| Model result              | Success or `InvalidTradeException`                                                                                                                                                                           |
| Action eligibility        | `false` or `true` for proposal, counteroffer, finalization, and bank exchange                                                                                                                                |
| Required viewer           | `Color.NONE` when the overlay is closed or trading has ended, `Color.RED` for the active player's screens, or `Color.BLUE` for the pending response                                                          |
| Rendered node and actions | Empty node or handoff prompt without trade actions, or the current screen with its actions                                                                                                                   |
| Trade command             | Propose, accept, refuse, counter, finalize, or bank trade with the confirmed actor and corresponding arguments. Other actions may send no trade command                                                      |
| View update               | Render the changed screen or handoff, render the overview from the updated session after success, show an error, close the overlay, or leave the view as it is                                               |

Controller tests stub action eligibility and check action availability and forwarded arguments. For successful commands, the mock can supply updated offers and trigger a render before returning. Verify the resulting screen and required viewer. The `GameSession` tests verify that a successful command notifies its observers.

**Step 4: Each choice**

| ID   | Methods under test                                                                  | State and action                                                                                                                                                                                                                                                                              | Expected output                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Implemented? |
|------|-------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------|
| TC1  | `open()`, `requiredViewer()`, `render()`                                            | Trading is closed. Attempt to open and render for Red.                                                                                                                                                                                                                                        | No refresh, `Color.NONE`, and an empty node with no trade actions.                                                                                                                                                                                                                                                                                                                                                                                                                                       | :x:          |
| TC2  | `open()`, `requiredViewer()`, `render()`, `onOpenProposal()`, `onPropose()`         | Open with zero offers. Red opens the proposal form. The proposal check first returns false, then true after Red changes the terms to offer Blue `[1 brick, 1 lumber]` for `[1 ore]`. Red submits and the model registers it.                                                                  | The overview and proposal form require Red. Opening the form refreshes the overlay. Submit is disabled with no command when the check is false. Once enabled, clicking it calls `TradeSession.proposePlayerTrade(RED, BLUE, give, receive)` once with the approved terms. The render triggered by the session shows Red's overview with one pending offer.                                                                                                                                               | :x:          |
| TC3  | `requiredViewer()`, `render()`, `onRequestResponse()`, `onAccept()`, `onFinalize()` | Two pending Red-to-Blue offers have identical terms and IDs `41` and `42`. Red requests a response to `42`. Render first for Red, then Blue. Blue accepts. The fulfillment check for `42` returns false, then true on a later render. Red finalizes.                                          | Both overview rows use their own IDs. The handoff shows Red only the prompt for Blue, then shows Blue only offer `42` with response actions. Sends accept for Blue and `42`. The render triggered by the session returns the required viewer to Red and shows the overview once Red is confirmed. Finalize is absent while the check is false. Once true, only `42` has Finalize. Clicking it sends finalize for Red and `42`. The render triggered by the session shows only the remaining offer, `41`. | :x:          |
| TC4  | `render()`, `onRequestResponse()`                                                   | Red clicks a response action captured on an overview. Before the click, the selected offer either disappeared while two others remained, or was accepted.                                                                                                                                     | Each variant shows a trade error, keeps the overview for Red, and submits no trade command.                                                                                                                                                                                                                                                                                                                                                                                                              | :x:          |
| TC5  | `render()`, `onDecline()`                                                           | Blue declines Red's only pending offer, `42`.                                                                                                                                                                                                                                                 | Sends refusal for Blue and `42`. The render triggered by the session returns the required viewer to Red and shows the empty overview once Red is confirmed.                                                                                                                                                                                                                                                                                                                                              | :x:          |
| TC6  | `render()`, `onCounter()`, `onFinalize()`                                           | Blue opens the counteroffer form for `42`. The counteroffer check first returns false, then true after Blue changes the terms to give `[1 ore]` for `[2 brick, 1 lumber]`. Blue submits. The model replaces `42` with pending counteroffer `57`, which can be fulfilled. Red clicks Finalize. | Submit is disabled with no command when the check is false. Once enabled, clicking it calls `TradeSession.counterPlayerTrade(BLUE, 42, give, receive)` once with the approved terms. The render triggered by the session returns the required viewer to Red and shows Finalize for `57` once Red is confirmed. Clicking it sends finalize for Red and `57`. The render triggered by the session shows the overview without `57`.                                                                         | :x:          |
| TC7  | `requiredViewer()`, `render()`, `onAccept()`                                        | Blue's response screen is rendered for `42`. The offer expires before Blue clicks Accept, and the model rejects the command. Trading stays open.                                                                                                                                              | Shows a trade error. The next render clears the selection and shows the current overview for Red.                                                                                                                                                                                                                                                                                                                                                                                                        | :x:          |
| TC8  | `requiredViewer()`, `render()`, `onOpenBankTrade()`, `onBankTrade()`                | Red opens the bank form and selects `4 brick` for `1 ore`. The eligibility check returns true. Red clicks Submit and the model accepts.                                                                                                                                                       | Opening the form refreshes the overlay for Red. Submit is enabled and sends the approved stacks with Red as actor. The render triggered by the session shows Red's overview.                                                                                                                                                                                                                                                                                                                             | :x:          |
| TC9  | `render()`                                                                          | Red enters `3 brick` for `1 ore` in the bank form. The eligibility check returns false.                                                                                                                                                                                                       | Keeps the bank form open with Submit disabled and sends no bank trade command.                                                                                                                                                                                                                                                                                                                                                                                                                           | :x:          |
| TC10 | `requiredViewer()`, `render()`                                                      | Trading ends while the response screen is open.                                                                                                                                                                                                                                               | Returns `Color.NONE` and renders an empty node with no trade actions.                                                                                                                                                                                                                                                                                                                                                                                                                                    | :x:          |
| TC11 | `onClose()`, `requiredViewer()`                                                     | Red closes the overview with no offer selected.                                                                                                                                                                                                                                               | Clears the overlay state and returns `Color.NONE`. The table's screen refresh removes the overlay.                                                                                                                                                                                                                                                                                                                                                                                                       | :x:          |
| TC12 | `onClose()`, `open()`, `render()`                                                   | Blue closes a pending response. Try its old callback, then reopen on Red's turn.                                                                                                                                                                                                              | Clears the overlay state and selection. The table's screen refresh removes the overlay. The retired callback sends no command. Reopening shows Red's overview with the pending offer still listed.                                                                                                                                                                                                                                                                                                       | :x:          |

