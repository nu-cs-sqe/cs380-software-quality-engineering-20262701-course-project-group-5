# Class GamePlayer

Classpath: catan.game_table.domain.player.GamePlayer

## class GamePlayer

Dataclass which represents one of the players in the game and stores references to their inventories.

### `public GamePlayer(playerData: PlayerData, inventory: PlayerInventory)`

Constructor for the game player stores, player data and inventory.

### `public getPlayerData()` : PlayerData

Getter for player data

### `public getInventory()` : PlayerInventory

Getter for inventory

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
