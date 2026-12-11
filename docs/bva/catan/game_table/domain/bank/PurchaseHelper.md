# Class PurchaseHelper

Classpath: `catan.game_table.domain.bank.PurchaseHelper`

## `public class PurchaseHelper`

Handles paid purchases and builds for configured players. The buyer's color selects the inventory to charge. The controller supplies the current player and decides when paid actions can be taken.

### `public PurchaseHelper(Bank bank, Map<Color, PlayerInventory> playerInventories, PlacementHelper placementHelper)`

Uses the shared bank, player inventories, and placement helper.

### `public void buyDevelopment(Color buyerColor) throws NotEnoughInventoryException`

Checks that the buyer has 1 grain, 1 wool, and 1 ore and that the deck has a card. On success, transfers those resources to the bank and adds the card drawn from the deck to the buyer's inventory. An unaffordable purchase or an empty deck throws `NotEnoughInventoryException` before changing either inventory or the deck.

### `public <T extends Piece> void build(Color buyerColor, T piece, Location location) throws NotEnoughInventoryException, InvalidPlacementException`

Checks that the buyer's inventory has a matching piece and can cover its cost. Asks `PlacementHelper` to find and cache valid spots for the piece. At least one valid spot is enough for the purchase. On success, transfers the cost from the buyer to the bank and removes the piece from the buyer's inventory. Insufficient resources or an unavailable piece throws `NotEnoughInventoryException`. An available piece of an unsupported type throws `IllegalArgumentException`. An empty set of valid spots throws `InvalidPlacementException` before payment or piece removal.

### `private boolean canAfford(PlayerInventory inventory, List<ResourceStack> cost)`

Checks whether the buyer can cover all required resource quantities. Covered through `buyDevelopment()` and `build()`.

## Boundary-Value Analysis

### Test: `buyDevelopment(Color buyerColor)`

**Step 1: Inputs / outputs**

| Inputs                                                                                     | Outputs                                                                                                                              |
|--------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------|
| Buyer color, the buyer's stock of each required resource, and the bank's development deck. | A card moves to the buyer and the cost moves to the bank, or the purchase is rejected without changing the deck or either inventory. |

**Step 2: Data types**

| Variable                                | Type   |
|-----------------------------------------|--------|
| buyer color used to select an inventory | Cases  |
| cards held of each required resource    | Counts |
| development cards remaining             | Count  |
| purchase result                         | Cases  |

**Step 3: Concrete values**

| Variable                              | Values                                                                                            |
|---------------------------------------|---------------------------------------------------------------------------------------------------|
| buyer color                           | A configured buyer with another configured player present                                         |
| resources held compared with the cost | Exactly 1 grain, 1 wool, and 1 ore, or 0 ore with grain and wool sufficient                       |
| development cards remaining           | One card, zero cards                                                                              |
| purchase result                       | Card delivered with exact payment, rejection for insufficient resources, rejection for empty deck |

**Step 4: Each choice**

Isolate the two rejection reasons by making the other requirement sufficient. Removed references to Knight due to scope reduction.

|             | Inputs                                                                                                                              | Expected output                                                                                                                                                       | Implemented?       |
|-------------|-------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | Red has exactly 1 grain, 1 wool, and 1 ore. Blue also has the required resources. The deck has one Year of Plenty. Red buys a card. | Red loses 1 grain, 1 wool, and 1 ore and gains the Year of Plenty. The bank gains those three resources and its deck becomes empty. Blue's inventory stays as it was. | :white_check_mark: |
| Test Case 2 | The bank reports that a development card is available. Red cannot pay the required 1 ore and tries to buy a card.                   | Throws `NotEnoughInventoryException` before drawing a card or transferring resources.                                                                                 | :white_check_mark: |
| Test Case 3 | Red has 1 grain, 1 wool, and 1 ore, and the deck is empty. Red tries to buy a card.                                                 | Throws `NotEnoughInventoryException`. Red and the bank retain their resource counts, and Red gains no card.                                                           | :white_check_mark: |

### Test: `build(Color buyerColor, T piece, Location location)`

**Step 1: Inputs / outputs**

| Inputs                                                                                                 | Outputs                                                                                                                    |
|--------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------|
| Buyer color, piece and its cost, buyer's piece inventory and resources, and available placement spots. | The cost moves to the bank and the piece leaves the buyer's inventory, or the purchase is rejected before either transfer. |

**Step 2: Data types**

| Variable                                                | Type                          |
|---------------------------------------------------------|-------------------------------|
| piece type                                              | Cases                         |
| whether the piece is available in the buyer's inventory | Boolean                       |
| cost                                                    | Collection of resource stacks |
| cards held compared with the cost for each type         | Counts                        |
| whether any valid spot exists                           | Boolean                       |
| build result                                            | Cases                         |

**Step 3: Concrete values**

| Variable                                                | Values                                                                                                                           |
|---------------------------------------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| piece type                                              | Road, city, settlement, or an unsupported piece such as a robber                                                                 |
| cost                                                    | Road: 1 brick and 1 lumber. City: 2 grain and 3 ore. Settlement: 1 brick, 1 lumber, 1 grain, and 1 wool.                         |
| whether the piece is available in the buyer's inventory | A matching piece is available, or the inventory has no matching piece                                                            |
| cards held compared with the cost for each type         | Enough for a settlement, exact city cost, road cost with 1 extra brick, city cost short by 1 ore                                 |
| whether any valid spot exists                           | At least one valid spot, or an empty set of valid spots                                                                          |
| build result                                            | Payment and piece removal, or rejection for insufficient resources, unavailable piece, unsupported piece type, or no valid spots |

**Step 4: Each choice**

Use the cost of each supported piece to verify that payment follows the supplied piece.

|             | Inputs                                                                                                                                         | Expected output                                                                                                   | Implemented?       |
|-------------|------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------|--------------------|
| Test Case 1 | Red has 2 brick and 1 lumber and an available Red road. The placement helper returns a valid spot.                                             | The road leaves Red's piece inventory. Red retains 1 brick and 0 lumber. The bank gains 1 brick and 1 lumber.     | :white_check_mark: |
| Test Case 2 | Red has exactly 2 grain and 3 ore and an available Red city. The placement helper returns a valid spot.                                        | The city leaves Red's piece inventory. Red's grain and ore drop to 0, and the bank gains 2 grain and 3 ore.       | :white_check_mark: |
| Test Case 3 | Red has 2 grain and 2 ore and an available Red city.                                                                                           | Throws `NotEnoughInventoryException` before transferring resources or removing the piece.                         | :white_check_mark: |
| Test Case 4 | Red has the road cost and an available Red road. The placement helper returns an empty set of valid spots.                                     | Throws `InvalidPlacementException` before transferring resources or removing the piece.                           | :white_check_mark: |
| Test Case 5 | Red requests a Blue road. Red's inventory reports no matching piece.                                                                           | Throws `NotEnoughInventoryException` before transferring resources or removing the piece.                         | :white_check_mark: |
| Test Case 6 | Red requests a Red road. Red's inventory reports no matching piece.                                                                            | Throws `NotEnoughInventoryException` before transferring resources or removing the piece.                         | :white_check_mark: |
| Test Case 7 | Red has an available settlement and can pay 1 brick, 1 lumber, 1 grain, and 1 wool. The placement helper returns a valid spot.                 | The settlement leaves Red's piece inventory. Red pays one of each required resource and the bank receives them.   | :white_check_mark: |
| Test Case 8 | Red requests a build using a mocked `Robber`. The inventory stub reports that the piece is available so the call reaches the piece-type check. | Throws `IllegalArgumentException` before checking placement spots, transferring resources, or removing the piece. | :white_check_mark: |
