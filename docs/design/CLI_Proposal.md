## `LobbyView`
### `LobbyView` User Story
A user runs the application. The name of the game pop ups up along with a prompt to hit enter to continue.

SETTLERS OF CATAN
Hit Enter to continue

Upon hitting enter a prompt for the number of players is populated. If a user enters a number besides 3 or 4 and error is displayed. 

Number of Players (3 or 4): 2
Error: Can only have 3 or 4 players

If the user enters 3 or 4 they proceed to a set of prompts for each player’s name. The prompts will come up with a pre-assigned color.

Number of Players (3 or 4): 3
Enter Blue Player’s name: Anthony
Enter Red Player’s name: Breanna
Enter Orange Player’s name: Daniel

The user is then prompted to start the game by hitting enter.

To begin Setup, hit enter

## `GameTableView`
### `GameTableView` User Story 1
There are 3 users and the game has just begun. Blue player is set to go first.

Blue Player Anthony’s Turn Begins
[B]uild
[I]nventory
[V]iew Board

If the player chooses to build, the PlacementController takes over and the PlacementView is populated. 
If the player chooses to view the board, it displays as completely empty with no road, cities, or settlements.

   A B C D E F G H I J K 
1        *   *   *
2      *   *   *   *
3      *   *   *   *
4    *   *   *   *   *
5    *   *   *   *   *
6  *   *   *   *   *   *
7  *   *   *   *   *   *
8    *   *   *   *   *
9    *   *   *   *   *
10     *   *   *   *
11     *   *   *   *
12       *   *   *
Lowercase letters represent that color player’s settlements.
Uppercase letters represent that color player’s cities.
Road (As Point Pairs):

### `GameTableView` User Story 2
There are 3 users and the game is in free play.  It’s the Red players turn and they can see the full menu of actions they can take.

Red Player Breanna’s Turn Begins
[B]uild
[I]nventory
[P]lay Development Card
[R]oll Dice
[T]rade
[V]iew Board

If a user selects any action besides Rolling Dice or View Board, they will be passed of to the relevant controller and view. 
If the user selects [V], given that we are in gameplay, the board might look like this:

   A B C D E F G H I J K 
1        *   *   *
2      *   B   *   *
3      *   *   *   *
4    *   *   *   *   *
5    O   *   *   *   O
6  *   *   *   *   *   *
7  *   *   *   b   *   *	
8    r   *   *   *   *
9    *   *   *   *   *
10     *   r   *   *
11     *   *   *   *
12       *   *   *

Lowercase letters represent that color player’s settlements.
Uppercase letters represent that color player’s cities.
Road (As Point Pairs):
-	Blue: (D1, C2), (D1, E2)
-	Red: (B5, C5), 
-	Orange:

If the player chooses [R] then a `DiceRollEvent Occurs`. Depending on what number is rolled, a `Hex` with that number token will produce and update the relevant player's inventory. If the active player's inventory is updated they will be notified.

Red Player Breanna’s Turn Begins
R
Breanna rolled a 5.
Breanna received 2 Wood.
Red Player Breanna’s Turn Ends

### `GameTableView` User Story 3
There are 3 users and the game is in free play.  It’s the Orange players turn and they can see the full menu of actions they can take but aren't sure what they want to do so they consult their inventory.

Orange Player Daniel’s Turn Begins
[B]uild
[I]nventory
[P]lay Development Card
[R]oll Dice
[T]rade
[V]iew Board
I

We display the user's inventory for them. And then redisplay their options

Resources: 1 Wood, 2 Grain, 3 Wool
Development Cards:

[B]uild
[I]nventory
[P]lay Development Card
[R]oll Dice
[T]rade
[V]iew Board





