# Class GameSession

Classpath: catan.game_table.domain.match_model.GameSession

## `class GameSession`

`GameSession` provides a facade for all the underlying systems of Catan, to make them accessible from one focal class.
It passes through all game state, bank, trade, development logic to its underlying helper classes.

Inherits `Observed` so it can notify controllers and views of game state info


# `GameSession(players: List<GamePlayer>)`

Basic constructor, only takes list of players

# `GameSession(players: List<GamePlayer>, gameState: GameState)`

Constructor that lets you start at a specific game state

# `GameSession(players: List<GamePlayer>, gameState: GameState, placementHelper : PlacementHelper, playerTradeHelper : PlayerTradeHelper, bankTradeHelper : BankTradeHelper, robberyHelper: RobberyHelper, developmentHelper: DevelopmentHelper, discardHelper: DiscardHelper)`

Constructor that lets you specify all underlying subsystems

### `getGamePhase()`: gamePhase

Getter

### `advanceGamePhase()`: void

Called after set up ends, or when a player wins

### `rollDice(player: Color, dice : Dice)` : void

Rolls the dice on behalf of a player, triggers resource production, updates turn state

### `getActivePlayer()` : Color

Getter

### `getGamePhase()` : GamePhase

Getter

### `getTurnPhase()` : TurnPhase

Getter

### `getBoard()` : GameBoard

Getter

### `getPlayers()` : List<GamePlayer>

Getter

### `getResourceHand(player : Color)` : List<ResourceStack>

Gets a player's hand in terms of resources

### `getDevelopmentHand(player : Color)` : List<Development>

Gets a player's public development cards

### `getPublicScore(player : Color)` : int

Gets a player's score, not counting victory point cards

### `getWinner()` : Optional<Color>

Getter, returns a player with more than 10 victory points, if any

### `endTurn(player : Color)` : void

Ends a player's turn, updates game state info

### `getLegalSetupLocations(player: Color)` : Set<Location>

Calculates locations valid for placing of first settlement for each player

### `placeStartingPiece(player : Color, location : Location)` : void

Self explanatory, throws an exception if the location is not in the list returned by `getLegalSetupLocations`

### `canBuyDevelopment(player : Color)` : boolean

Checks whether player can afford to buy a development card

### `buyDevelopment(player : Color)` : void

Player buys a random development card from the bank, throws an exception if can't afford

### `getPlayableDevelopmentCards(player : Color)` : List<Development>

Gets the cards owned by a player that can be played at the current game and turn phase

### `playDevelopment(player : Color, card : Development)` : void

Plays a development card, if it is not in the list provided by getPlayableDevelopmentCards, throws an exception

### `getPendingDevelopmentChoice()` : Optional<Development>

If a development card is played, but its effects have not yet resolved, that card is returned by this method

### `canChooseYearOfPlenty(player : Color, cards : List<ResourceStack>)` : boolean

Checks whether bank has enough of the resources requested to perform a year of plenty development card

### `getLegalFreeRoads(player : Color)` : Set<Edge>

gets valid locations for roads

### `chooseYearOfPlenty(player : Color, cards : List<ResourceStack>)` : void

Specifies resources requested for year of plenty dev card

### `chooseMonopoly(player : Color, type : Class<? extends ResourceStack>)` : void

Specifies which resource to monopolize after a monopoly card gets played

### `placeFreeRoad(player : Color, edge : Edge)` : void

Places a road for free after a road builder card is played

### `getValidBuildingPlacements(player: Color, piece : PieceType)` : List<Location>

Gets list of valid places to build a city/settlement (returns vertices) or roads (returns edges)

### `canAffordPiece(player: Color, type: PieceType)`: boolean

Checks whether a player can afford to buy a given piece

### `build(player : Color, type : PieceType, location : Location)` : void

Make the player buy and build the specified piece at the specified location, fails if can't afford, or illegal placement

### `canPlaceForFree(player : Color, type : PieceType)` : boolean

Checks whether the game is in the setup phase and players can still place buildings and roads for free

### `place(player : Color, type : PieceType, location : Location)` : void

Places a road/building for free, fails if not in game set up phase

### `canOfferBeFulfilled(trade : TradeOffer)`: boolean

Checks whether both players specified in the trade offer can afford the trade

### `proposePlayerTrade(player: Color, otherPlayer: Color, give: List<ResourceStack>, receive: List<ResourceStack>)` : int 
Player publicly proposes a trade, may throw `InvalidTradeException` on a malformed trade.
If successful, returns an integer representing an offer ID for the given offer


### `counterPlayerTrade(player: Color, originalOfferID: int, give: List<ResourceStack>, receive: List<ResourceStack>)` : void 
Player publicly proposes a counter offer on any offer which they might have received, 
may throw `InvalidTradeException` on a malformed trade, or if the original offer does not exist in the offer log


### `acceptPlayerTrade(player: Color, offerID: int)` : void

Player accepts trade offer made towards them, if it exists in the offer log

### `refusePlayerTrade(player: Color, offerID: int)` : void

Player refuses a trade offer, if it exists in the offer log

### `finalizePlayerTrade(player: Color, offerID: int)` : void

Original trade proposer acknowledges that their offer has been accepted by another player, the trade happens,
throws an exception if trade is malformed or does not exist it the offer log

### `canTradeWithBank(player: Color, give : ResourceStack, receive ResourceStack)`: boolean

Checks whether the trade ratio of a proposed bank trade is valid

### `tradeWithBank(player: Color, give : ResourceStack, receive : ResourceStack)` : void 
throws InvalidTradeException

Player trades with the bank, raises an exception if the ratio is not valid

### `isTradingOpen()` : boolean

Checks whether the current turn phase allows for trading

### `getOpenTradeOffers(viewer : Color)` : Map<Integer, TradeOffer>

Gets the trade offer log

### `getNextDiscarder()` : Optional<Color>

Gets a player that needs to discard cards upon a robber / knight card play

### `getRequiredDiscardCount(player : Color)` : int

Gets the amount of cards a player needs to discard upon a robber / knight card play

### `getLegalRobberDestinations()` : Set<Hex>

Gets valid hexes for the robber to be placed next

### `getEligibleRobberVictimsAtHex(hex: Hex)` : Set<Color>

Gets players who can be robbed by the robber at a specified hex

### `discardForRobber(player : Color, cards : List<ResourceStack>)` : void

Player discards cards

### `canMoveRobber(robber: Robber, hex: Hex)`: boolean

Checks whether robber can move to a given location

### `moveRobber(player : Color, destination : Hex)` : void

Moves the robber

### `stealForRobber(player : Color, victim : Color)` : void

Player steals a card from their victim


## Boundary-Value Analysis

### Method under test: `advanceGamePhase`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
|internal game phase| internal game phase|

**Step 2: Data types**
| Variable | Type |
|---|---|
|internal game phase| enum |

**Step 3: Concrete values**
| Variable | Values |
|---|---|
|internal game phase| SETUP, REGULAR, GAME_OVER|

**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | internal game phase: SETUP | internal hame phase: REGULAR | :x: |
| Test Case 2 | internal game phase: REGULAR | internal hame phase: GAME_OVER | :x: |
| Test Case 3 | internal game phase: GAME_OVER | internal hame phase: GAME_OVER | :x: |

### Method under test: `rollDice`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, dice | internal current player, triggering production|


**Step 2: Data types**
| Variable | Type |
|---|---|
| current player | Enum |
| dice | Dice |
| internal current player | Enum |
| production | call was made or not|


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player| blue, none |
| dice | dice |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: Color.Blue, dice: Dice | internal current player, calls `Hex.produceResources` | :x: |
| Test Case 2 | player: Color.None | `Exception(a player must roll the dice)` | :x: |

### Method under test: `getWinner`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| list of internal player states| winner (optional) |


**Step 2: Data types**
| Variable | Type |
|---|---|
| list of internal player states| Collection of Player |
| result/ winner | enum or empty |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| list of internal players| list of one player with 0 pts, list of one player with 10 pts |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | list of players {Blue:o pts}  | Option.empty | :x: |
| Test Case 2 | list of players {Blue:10 pts} | option.has(Color.Blue) | :x: |


### Method under test: `endTurn`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, internal turn phase | internal turn phase, internal active player|

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | enum |
| internal active player | Option(Color enm or empty) |
| internal turn phase| turn phase enum |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none|
| internal turn phase | roll, action (could be anything else) |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, internal turn phase: action | internal player: blue, internal turn phase: roll | :x: |
| Test Case 3 | player: blue, internal turn phase: roll | `Exception(player needs to roll before ending turn)` | :x: |


### Method under test: `isTradingOpen`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| internal turn phase | yes/no |

**Step 2: Data types**
| Variable | Type |
|---|---|
| internal turn phase | enum of turn phase |
| output | boolean |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| internal turn phase| action, roll (or anything else) |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | internal turn phase: action  | true | :x: |
| Test Case 2 | internal turn phase: roll | false | :x: |

### Method under test: `canBuyDevelopment(player : Color)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player | boolean |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| output | boolean |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue (with enough stuff in inventory), none, blue (witout enough stuff)|


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none | `Exception(must have a player)` | :x: |
| Test Case 2 | player: blue (has enough resources, mock call to inventory get resources) | true | :x: |
| Test Case 3 | player: blue (does not have enough resources, mock call to inventory get resources) | false | :x: |


### Method under test: `buyDevelopment(player : Color) : void`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player | internal player inventory  |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| player inventory | Player Inventory |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue (with enough stuff in inventory), none, blue (witout enough stuff)|


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none | `Exception(must have a player)` | :x: |
| Test Case 2 | player: blue (has enough resources, mock call to inventory get resources) | mock call to bank for trade and to draw a random development card, player has that development card in their inventory | :x: |
| Test Case 3 | player: blue (does not have enough resources, mock call to inventory get resources) | mock call to bank for trade, bank rejects, `Exception(player is broke)` | :x: |


### Method under test: `getPlayableDevelopmentCards(player : Color) : List<DevelopmentType>`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, player inventory | list of development cards that are playable  |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| player inventory | Player Inventory |
| result | Collection of DevelopmentType enum|


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| player inventory | has no cards, has one playable card, has one unplayable card |



**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none | `Exception(must have a player)` | :x: |
| Test Case 2 | player: blue, inventory: no cards | mock call to development.canPlay, empty list | :x: |
| Test Case 3 | player: blue, inventory: 1 unplayable card | mock call to development.canPlay, empty list | :x: |
| Test Case 3 | player: blue, inventory: 1 playable card | mock call to development.canPlay, list with that one playable card | :x: |


### Method under test: `playDevelopment(player : Color, card : Development)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, player inventory | internal pending effect, call to Development.beginEffect() |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| internal active development | Option(developmentType enum or empty) |
| player inventory | Player inventory |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| player inventory | has 0 cards, has the card specified and is playable, has the card specified and is not playable |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, inventory has no cards | `Exception(card doesnt exist)` | :x:|
| Test Case 3 | player: blue, inventory has the card but is not playable | `Exception(that card is not playable)` | :x: |
|
| Test Case 4 | playber: blue, inventory has the card and is playable | mock call to Development.beginEffect() | :x: |


### Method under test: `getPendingDevelopmentChoice(): Optional<DevelopmentType>`

is a getter


### Method under test: `canChooseYearOfPlenty(player : Color, card : cards : List<ResourceStack>)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, cards, bank inventory | yes/no |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| cards | list of resource stack |
| bank | bank |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| cards | 1 resource total, 2 resources total, 3 resources total |
| bank | has enough cards, does not have enough cards|


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, resources: 1 grain | false | :x: |
| Test Case 3 | player: blue, resources: 3 grain | false | :x: |
| Test Case 4 | player: blue, resources: 2 grain, bank dont have enough | mock call to bank inventory | false | :x: |
| Test Case 5 | player: blue, resources: 2 grain, bank has enough | mock call to bank inventory, true | :x: |

### Method under test: `ChooseYearOfPlenty(player : Color, card : cards : List<ResourceStack>)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, cards, bank inventory | call to `DevelopmentHelper.chooseYearOfPlenty` |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| cards | list of resource stack |
| bank | bank |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| cards | 1 resource total, 2 resources total, 3 resources total |
| bank | has enough cards, does not have enough cards|


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, resources: 1 grain | `Exception(must request 2)` | :x: |
| Test Case 3 | player: blue, resources: 3 grain | `Exception(must request 2)` | :x: |
| Test Case 4 | player: blue, resources: 2 grain, bank dont have enough | `Exception(bank is broke)` | false | :x: |
| Test Case 5 | player: blue, resources: 2 grain, bank has enough | `mock call to DevelopmentHelper.chooseYearOfPlenty` | :x: |

### Method under test: `chooseMonopoly(player : Color, type : Class<? extends ResourceStack>)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, resourceStack inheriting class | call to `Monopoly.monopolize` or exception |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| type | class type |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| type | Grain (does same thing regardless of class) |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, type: grain | call to `DevelopmentHelper.chooseMonopoly` | :x: |


### Method under test: `placeFreeRoad(player : Color, edge : Edge)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, edge | call to `DevelopmentHelper.placeFreeRoad` |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| edge | edge |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| edge | valid edge, invalid edge (will just mock placement helper call anyway) |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, type: valid edge | call to `DevelopmentHelper.placeFreeRoad` | :x: |
| Test Case 3 | player: blue, type: invalid edge | `Exception(cant build there)` | :x: |


### Method under test: `getLegalFreeRoads(player : Color) : Set<Edge>`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player | call to `DevelopmentHelper.getLegalFreeRoads` |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue | mock calls to `DevelopmentHelper.getLegalFreeRoads`| :x: |


### Method under test: `getValidBuildingPlacements(player: Color, piece : PieceType) : List<Location>`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, piece | call to `PlacementHelper.getValidBuildingPlacements` |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| piece | road / city / settlement / harbor / robber |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| piece | road / city / settlement / harbor / robber |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, piece: Robber | empty list | :x: |
| Test Case 3 | player: blue, piece: harbor | empty list | :x: |
| Test Case 4 | player: blue, piece: road | mock call to `PlacementHelper.getValidBuildingPlacements`, resulting list doesnt really matter | :x: |
| Test Case 5 | player: blue, piece: settlement | mock call to `PlacementHelper.getValidBuildingPlacements`, resulting list doesnt really matter | :x: |
| Test Case 6 | player: blue, piece: city | mock call to `PlacementHelper.getValidBuildingPlacements`, resulting list doesnt really matter | :x: |


### Method under test: `canAffordPiece(player: Color, type: PieceType) : boolean`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, piece, player inventory | yes/no |

**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| piece | road / city / settlement / harbor / robber |
| player inventory | has enough stuff, not enough stuff |


**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| piece | road / city / settlement / harbor / robber |


**Step 4: Each choice**
|              | Input | Expected output | Implemented? |
|--------------|----------------------------------------|----------------------------|--------------|
| Test Case 1 | player: none  | `Exception(none player cant end turn)` | :x: |
| Test Case 2 | player: blue, piece: robber  | `Exception(cant buy robber)` | :x: |
| Test Case 3 | player: blue, piece: harbor  | `Exception(cant buy harbor)` | :x: |
| Test Case 4 | player: blue, piece: road, inventory: has enough stuff  | true | :x: |
| Test Case 5 | player: blue, piece: settlement, inventory: does  not have enough stuff  | false | :x: |
| Test Case 6 | player: blue, piece: city, inventory: has enough stuff  | true | :x: |

### Method under test: `build(player: Color, piece: Piece, location: Location)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, piece, location, player inventory | state of board, or `InvalidPlacementException`, or `NotEnoughResourcesException`, whether `PurchaseHelper#build()` has been called |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| player inventory | player inventory |
| piece | buyable piece (road / settlement / city are valid, harbor / robber are not valid) |
| location | Hex, Edge, or vertex, roads go on edges, settlements/cities on points |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| piece | road, city, settlement, harbor, robber |
| location | hex, edge, vertex (actual internal values don't really matter here) |
| player inventory | player has or doesn't have enough resources |
| player | blue, none |

**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1  | item: City, location: vertex, player inventory: has enough resources       | add piece to inventory, `PurchaseHelper#build()` has been called | :x: |
| Test Case 2  | item: Settlement, location: Hex, player inventory: has enough resources          | `InvalidPlacementException`                                      | :x: |
| Test Case 3  | item: Settlement, location: Edge, player inventory: has enough resources         | `InvalidPlacementException`                                      | :x: |
| Test Case 4  | item: road, location: Edge, player inventory:has enough resources          | add piece to inventory, `PurchaseHelper#build()` has been called | :x:                |
| Test Case 5  | item: road, location: vertex, player inventory: has enough resources       | `InvalidPlacementException`                                      | :x:                |
| Test Case 6  | item: road, location: hex, player inventory: has enough resources          | `InvalidPlacementException`                                      | :x:                |
| Test Case 7  | item: harbor, rest of stuff doesnt matter                                 | `InvalidPlacementException`                                      | :x:                |
| Test Case 8  | item: robber, rest of stuff doesnt matter                                 | `InvalidPlacementException`                                      |  :x: |
| Test Case 9 | item: settlement, location: Vertex, player inventory: not enough resources   | rethrows `NotEnoughInventoryException`                           | :x:                |


### Method under test: `place(player: Color, piece: Piece, location: Location)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, piece, location | state of board, or `InvalidPlacementException`, or `NotEnoughResourcesException`, whether `PlacementHelper#place()` has been called |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| player inventory | player inventory |
| piece | buyable piece (road / settlement / city are valid, harbor / robber are not valid) |
| location | Hex, Edge, or vertex, roads go on edges, settlements/cities on points |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| piece | road, city, settlement, harbor, robber |
| location | hex, edge, vertex (actual internal values don't really matter here) |
| player | blue, none |

**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1  | item: City, location: vertex     | add piece to inventory, `PurchaseHelper#build()` has been called | :x: |
| Test Case 2  | item: Settlement, location: | `InvalidPlacementException`                                      | :x: |
| Test Case 3  | item: Settlement, location: Edge    | `InvalidPlacementException`                                      | :x: |
| Test Case 4  | item: road, location: Edge     | add piece to inventory, `PurchaseHelper#build()` has been called | :x:                |
| Test Case 5  | item: road, location: vertex    | `InvalidPlacementException`                                      | :x:                |
| Test Case 6  | item: road, location: hex   | `InvalidPlacementException`                                      | :x:                |
| Test Case 7  | item: harbor, rest of stuff doesnt matter                                 | `InvalidPlacementException`                                      | :x:                |
| Test Case 8  | item: robber, rest of stuff doesnt matter                                 | `InvalidPlacementException`                                      |  :x: |


### Method under test: `canPlaceForFree(player : Color, type : PieceType) : boolean`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, piece, game phase, pending effect | yes/no |


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| piece type | enum: harbor / settlement / city / robber/ building|
| game phase | enum: set up, regular, game over |
| pending effect | option(development or empty) |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| piece | road, city, settlement, harbor, robber |
| game phase | setup, regular, game over |
| player | blue, none |
| pending effect | road builder, empty, other(lets choose monopoly) |

**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: none | `Exception(player cant be none)` | :x: |
| Test Case 2 | player: blue, phase: set up, piece: city | false | :x: |
| Test Case 3 | player: blue, phase: set up, piece: settlement | true | :x: |
| Test Case 4 | player: blue, phase: set up, piece: road | true | :x: |
| Test Case 5 | player: blue, phase: regular, piece: city | false | :x: |
| Test Case 6 | player: blue, phase: regular, piece: settlement | false | :x: |
| Test Case 7 | player: blue, phase: regular, piece: settlement | false | :x: |
| Test Case 8 | player: blue, phase: regular, piece: road, pending effect: road builder | true | :x: |
| Test Case 9 | player: blue, phase: regular, piece: road, pending effect: none | true | :x: |
| Test Case 10 | player: blue, phase: regular, piece: road, pending effect: ,pmp[p;u] | true | :x: |


### Method under test `canOfferBeFulfilled(tradeOfferId : int): boolean`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| offerID, player inventories, offer state, PlayerTradeHelper log | yes/no| 


**Step 2: Data types**
| Variable | Type |
|---|---|
| offerID | int |
| player inventories | player inventories |
| player trade helper log | Map<int, TradeOffer> |
| output | boolean |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| offerID | doesnt really matter, 0 |
| player inventories | both have the stuff, 1 has the stuff (both directions). In this case Stuff: <give 1 ore, receive 1 brick> |
| player trade helper log | condtains offer id, does not contain offer id |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | tradeOfferId: 0, PlayerTradeHelper does not have it in its log | `Exception(offer does not exist)` | :x: |
| Test Case 2 | tradeOfferID: 0, exists in playertradehelper log, proposer inv: empty | false | :x: |
| Test Case 2 | tradeOfferID: 0, exists in playertradehelper log, receiver inv: empty | false | :x: |
| Test Case 2 | tradeOfferID: 0, exists in playertradehelper log, proposer inv: empty | false | :x: |
| Test Case 2 | tradeOfferID: 0, exists in playertradehelper log, proposer: 1 ore, reciver 1 brick | true | :x: |

### Method under test `proposePlayerTrade(player: Color, otherPlayer: Color, give: List<ResourceStack>, receive: List<ResourceStack>) : int`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, other player, give, receive | trade offer id | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| other player | color enum |
| give | collection of resource stack |
| receive | collecdtion of resource stack |
| offer id | int |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| other player | none, red, blue |
| give | empty list, 1 lumber |
| receive | empty list, 1 ore |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | otherPlayer: None | `InvalidTradeException(invalid player to)` | :x: |
| Test Case 3 | player: blue, otherPlayer: blue | `InvalidTradeException(cannot go to same player)` | :x: |
| Test Case 4 | player: blue, otherPlayer: red, give: empty, receive: 1 ore | mock call to `PlayerTradeHelper.proposePlayerTrade(trade offer)`, return hash | :x: |
| Test Case 4 | player: blue, otherPlayer: red, give: 1 lubmer, receive: empty | mock call to `PlayerTradeHelper.proposePlayerTrade(trade offer)`, return hash | :x: |


### Method under test `counterPlayerTrade(player: Color, originalTradeOfferId : int, give: List<ResourceStack>, receive: List<ResourceStack>) : int`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, original trade offer, give, receive | trade offer id | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| other player | color enum |
| original offer id | int |
| give | collection of resource stack |
| receive | collecdtion of resource stack |
| offer id | int |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| give | empty list, 1 lumber |
| receive | empty list, 1 ore |
| original offer id | -1 (doesnt exist in PlayerTradeHelper), 1 (Exists) |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | trade offer -1 is not in PlayerTradeHelper logo | `Exception(cant counter non existing trade offer)` | :x: |
| Test Case 3 | trade offer 1 is in PlayerTradeHelper logo, give: 1 lumber, receive: empty | return trade offer hash | :x: |
| Test Case 4 | trade offer 1 is in PlayerTradeHelper logo, give: empty, receive: 1 ore | return trade offer hash | :x: |

### Method under test `acceptPlayerTrade(player: Color, tradeOfferId : int)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, trade offer id | call to `PlayerTradeHelper.acceptPlayerTrade` | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| trade offer id | int |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| trade offer id | -1 (doesnt exist in PlayerTradeHelper), 1 (Exists) |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | trade offer -1 is not in PlayerTradeHelper logo | `Exception(cant counter non existing trade offer)` | :x: |
| Test Case 3 | trade offer 1 is in PlayerTradeHelper logo | mock call to `PlayerTradeHelper.acceptPlayerTrade` | :x: |

### Method under test `refusePlayerTrade(player: Color, tradeOfferId : int)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, trade offer id | call to `PlayerTradeHelper.refusePlayerTrade` | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| trade offer id | int |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| trade offer id | -1 (doesnt exist in PlayerTradeHelper), 1 (Exists) |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | trade offer -1 is not in PlayerTradeHelper logo | `Exception(cant counter non existing trade offer)` | :x: |
| Test Case 3 | trade offer 1 is in PlayerTradeHelper logo | mock call to `PlayerTradeHelper.refusePlayerTrade` | :x: |


### Method under test `finalizePlayerTrade(player: Color, tradeOfferId : int)`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, trade offer id | call to `PlayerTradeHelper.finalizePlayerTrade` | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| trade offer id | int |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| trade offer id | -1 (doesnt exist in PlayerTradeHelper), 1 (Exists) |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | trade offer -1 is not in PlayerTradeHelper logo | `Exception(cant counter non existing trade offer)` | :x: |
| Test Case 3 | trade offer 1 is in PlayerTradeHelper logo | mock call to `PlayerTradeHelper.finalizePlayerTrade` | :x: |


### Method under test `canTradeWithBank(player: Color, give : ResourceStack, receive ResourceStack): boolean`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, give, receive, board state | call to `BankTradeHelper.canTradeWithBank` | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| give | resource stack |
| recieve | resource stack |
| board state | game board |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| give | 1 lumber, 2 lumber, 3 lumber, 4 lumber |
| receive | 1 ore, 2 ore |
| game board state | player has harbor, player does not have harbor |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | player: blue, give: 1 lumber, receive: 1 ore, no harbor | false | :x: |
| Test Case 3 | player: blue, give: 3 lumber, receive: 1 ore, no harbor | false | :x: |
| Test Case 4 | player: blue, give: 2 lumber, receive: 1 ore, no harbor | false | :x: |
| Test Case 5 | player: blue, give: 4 lumber, receive: 1 ore, no harbor | true | :x: |
| Test Case 6 | player: blue, give: 3 lumber, receive: 1 ore, 3-1 harbor | true | :x: 
| Test Case 7 | player: blue, give: 2 lumber, receive: 1 ore, 2-1 harbor | true | :x: |


### Method under test `tradeWithBank(player: Color, give : ResourceStack, receive ResourceStack): boolean`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, give, receive, board state | call to `BankTradeHelper.tradeWithBank` | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| give | resource stack |
| recieve | resource stack |
| board state | game board |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |
| give | 1 lumber, 2 lumber, 3 lumber, 4 lumber |
| receive | 1 ore, 2 ore |
| game board state | player has harbor, player does not have harbor |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: None | `InvalidTradeException(invalid player from)` | :x: |
| Test Case 2 | player: blue, give: 1 lumber, receive: 1 ore, no harbor  | `Exception(trade ratio witout harbor should be give 4, receive 1)` | :x: |
| Test Case 3 | player: blue, give: 3 lumber, receive: 1 ore, no harbor  | `Exception(trade ratio witout harbor should be give 4, receive 1)` | :x: |
| Test Case 4 | player: blue, give: 2 lumber, receive: 1 ore, no harbor  | `Exception(trade ratio witout harbor should be give 4, receive 1)` | :x: |
| Test Case 5 | player: blue, give: 4 lumber, receive: 1 ore, no harbor  | mock call to `Bank.tradeWithBank` | :x: |
| Test Case 6 | player: blue, give: 3 lumber, receive: 1 ore, 3-1 harbor | mock call to `Bank.tradeWithBank` | :x: 
| Test Case 7 | player: blue, give: 2 lumber, receive: 1 ore, 2-1 harbor | mock call to `Bank.tradeWithBank` | :x: |


### Method under test `getOpenTradeOffers(viewer : Color) : Map<Integer, TradeOffer>`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| viewer | call to `PlayerTradeHelper.getOpenTradeOffers`, map of int -> offer | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| viewer | color enum |
| output | map of int -> offer |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | none, blue |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | viewer: blue | mock call to `PlayerTradeHelper.getOpenTradeOffers`, returns a map of int to trade offers filtered with viewer as receiver / proposer | :x: |
| Test Case 1 | viewer: none | `Exception(viewer cant be none)` | :x: |


### Method under test `getNextDiscarder() : Optional<Color>`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| internal discarders queue | player color or none | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| internal discarders queue | collection of color enum |
| output | option(color or none) |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| internal discarders queue | empty, {blue}, {blue, red} |


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | internal queue: empty | empty | :x: |
| Test Case 2 | internal queue: {blue} | blue | :x: |
| Test Case 3 | internal queue: {blue, red} | blue | :x: |


### Method under test `getRequiredDiscardCount(player : Color) : int`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, player inventories | number of cards to discard | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| player inventory | player inventory |
| results | natural number |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| player inventory | has 7, has 8  resource stack totals|


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: none | `Exception(player cannot be none)` | :x: |
| Test Case 2 | player: blue, inventory has 7 resource stacks total | 0 | :x: |
| Test Case 3 | player: blue, inventory has 8 resource stacks total | 4 | :x: |

### Method under test `discardForRobber(player : Color, cards : List<ResourceStack>) : void`

**Step 1: Inputs / outputs**
| Inputs | Outputs |
|---|---|
| player, cards, player inventories | call to discard helper | 


**Step 2: Data types**
| Variable | Type |
|---|---|
| player | color enum |
| cards | collection of resource stack |
| player inventories | player inventory |

**Operations:**
none

**Step 3: Concrete values**
| Variable | Values |
|---|---|
| player | blue, none |
| cards | sum total: 0, sum total: 4 |
| player inventory | has 7, has 8  resource stack totals|


**Step 4: Each choice**

|              | Inputs                                                                    | Expected output                                                  | Implemented?       |
|--------------|---------------------------------------------------------------------------|------------------------------------------------------------------|--------------------|
| Test Case 1 | player: none | `Exception(player cannot be none)` | :x: |
| Test Case 2 | player: blue, inventory has 7 resource stacks total, cards sum to 0 | call to `DiscardHelper` | :x: |
| Test Case 3 | player: blue, inventory has 8 resource stacks total, cards sum to 4 | call to `DiscardHelper` | :x: |
| Test Case 4 | player: blue, inventory has 8 resource stacks total, cards sum to 0 | `Exception(need to discard more)` | :x: |
