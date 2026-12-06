# Class GamePlayer

Classpath: catan.game_table.domain.player.GamePlayer

## class GamePlayer

Dataclass which represents one of the players in the game and stores references to their inventories.

### `public GamePlayer(playerData: PlayerData, inventory: PlayerInventory)`

Constructor for the game player stores, player data and inventory.

### `public getPlayerData()` : PlayerData

Getter for player data

### `public getVictoryPoints()` : int

Getter for victory points

### `public addVictoryPoints(points : int)` : void

Adds `points` to victory points total, raises `IllegalArgumentException` if `points` is negative

### `public removeVictoryPoints(points : int)` : void

Removes `points` from victory points total, raises `IllegalArgumentException` if `points` is negative

### `public getAwards()` : List<Award>

Getter for awards list

### `public addAward(award : Award)` : void

Adds award to awards list

### `public removeAward(award : Award)` : void

removes award from award list, raises `NoSuchElement` if not found


### `public addPiece(piece : Piece)` : void

Adds piece to inventory. Just passes logic through to `PlayerInventory#addPiece`

### `public hasPiece(piece : Piece)` : boolean

Checks if equivalent piece exists in the inventory. Just passes logic through to `PlayerInventory#hasPiece`

### `public removePiece(piece : Piece)` : void

Removes equivalent piece if able, throws `NotEnoughInventoryException` if empty. Just passes logic through to `PlayerInventory#removePiece`

### `public addResources(stack : ResourceStack)` : void

Adds resources to the inventory. Just passes logic through to `PlayerInventory#addResources`

### `public hasResources(stack : ResourceStack)` : boolean

Checks if inventory has a greater than or equal resource stack to the one specified.  Just passes logic through to `PlayerInventory#hasResources`

### `public removeResources(stack : ResourceStack)` : void

Remove resources from inventory if able, throws `NotEnoughResourcesException` if empty. Just passes logic through to `PlayerInventory#removeResources`

### `public addDevelopment(development : DevelopmentType)` : void

Adds a development card. Just passes logic through to `PlayerInventory#addDevelopment`

### `public hasDevelopment(development : DevelopmentType)` : boolean

Checks if equivalent development card exists in the inventory. Just passes logic through to `PlayerInventory#hasDevelopment`

### `public removeDevelopment(development : DevelopmentType)` : void

Removes development card from inventory if able, throws `NotEnoughInventoryException` if empty.  Just passes logic through to `PlayerInventory#removeDevelopment`


## Boundary-Value Analysis

### Method under test: `addVictoryPoints(points : int): void`


**Step 4: Each choice** 

|              | Inputs                                                     | Expected output | Implemented?       |
|--------------|------------------------------------------------------------|-----------------|--------------------|
| Test Case 1  | adds 1                        | internal points is 1 after           | :white_check_mark: |
| Test Case 2  | adds 2                        | internal points is 2 after           | :white_check_mark: |
| Test Case 3  | adds -1                        | illegal argument exception           | :white_check_mark: |
| Test Case 4  | adds 0                        | internal points is 0 after           | :white_check_mark: |


### Method under test: `removeVictoryPoints(points : int): void`

**Step 4: Each choice** 

|              | Inputs                                                     | Expected output | Implemented?       |
|--------------|------------------------------------------------------------|-----------------|--------------------|
| Test Case 1  | has 5 at first, remove 1                        | internal points is 4 after           | :white_check_mark: |
| Test Case 2  | has 2 at first, remove 2                        | internal points is 0 after           | :white_check_mark: |
| Test Case 3  | removes -1                        | illegal argument exception           | :white_check_mark: |
| Test Case 4  | has 0, removes 1                        | illegal argument exception           | :white_check_mark: |


### Method under test: `public addAward(award : Award): void`

**Step 4: Each choice** 

|              | Inputs                                                     | Expected output | Implemented?       |
|--------------|------------------------------------------------------------|-----------------|--------------------|
| Test Case 1  | add 2 awards                        | list has 2 awards           | :white_check_mark: |
| Test Case 2  | add 1 award                        | list has 1 award           | :white_check_mark: |


### Method under test: `public removeAward(award : Award): void`

**Step 4: Each choice** 

|              | Inputs                                                     | Expected output | Implemented?       |
|--------------|------------------------------------------------------------|-----------------|--------------------|
| Test Case 1  | remove 1 award from empty list                        | NoSuchElementException          | :white_check_mark: |
| Test Case 2  | remove 1 award from list with that one award                        | list is empty           | :white_check_mark: |
| Test Case 3  | remove 1 award from list with that one award and one other award                        | list has one award           | :white_check_mark: |
| Test Case 3  | remove 1 award from list with a different award                       | NoSuchElementException           | :white_check_mark: |



### Method under test: `public addPiece(piece : Piece) : void

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter|  calls `PlayerInventory#addPiece()`| :white_check_mark: |


### Method under test: `public hasPiece(piece : Piece) : boolean

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter | calls `PlayerInventory#hasPiece()`| :white_check_mark: |


### Method under test: `public removePiece(piece : Piece) : void

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter | calls `PlayerInventory#removePiece()`| :white_check_mark: |


### Method under test: `public addResources(stack : ResourceStack) : void

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter | calls `PlayerInventory#addResources()`| :white_check_mark: |


### Method under test: `public hasResources(stack : ResourceStack) : boolean

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter | calls `PlayerInventory#hasResources()`| :white_check_mark: |


### Method under test: `public removeResources(stack : ResourceStack) : void

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter | calls `PlayerInventory#removeResources()`| :white_check_mark: |


### Method under test: `public addDevelopment(development : DevelopmentType) : void

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter| calls `PlayerInventory#addDevelopment()`| :white_check_mark: |


### Method under test: `public hasDevelopment(development : DevelopmentType) : boolean

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter| calls `PlayerInventory#hasDevelopment()`| :white_check_mark: |


### Method under test: `public removeDevelopment(development : DevelopmentType) : void

**Step 4: Each choice** 

|| Inputs| Expected Output | Implemented? |
|---|---|----|---|
| Test Case 1 | doesnt matter| calls `PlayerInventory#removeDevelopment()`| :white_check_mark: |