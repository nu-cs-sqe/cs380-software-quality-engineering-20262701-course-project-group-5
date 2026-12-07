## `LobbyView`
### `LobbyView` User Story
A user runs the application. The name of the game pop ups up along with a prompt to hit enter to continue.

SETTLERS OF CATAN
Hit Enter to continue

Upon hitting enter a prompt asking the users to select a language will pop up.

1. English
2. Español 
Enter the number to choose the language:

Upon hitting entering a number, the language will be set for the game. A prompt for the number of players is then 
populated. If a user enters a number besides 3 or 4 and error is displayed. 

Number of Players (3 or 4): 2
Error: Can only have 3 or 4 players

If the user enters 3 or 4 they proceed to a set of prompts for each player’s name. The prompts will come up with a 
pre-assigned color.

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
Inventory:
 - Resources:
 - Development Cards:
Actions to Take (type letter hit Enter):
1. Build
2. View Board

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
There are 3 users and the game is in free play.  It’s the Red players turn and they can see the set of actions that
start a players turn every time they play.

Red Player Breanna’s Turn Begins
Inventory:
- Resources: 1 Grain, 3 Wood, 4 Wool
- Development Cards: Victory Point Card
Actions to Take (type number hit Enter):
You must Roll Dice to continue your turn.

1. Roll Dice
2. Play Development Card
3. View Board

If the player chooses 1 then a `DiceRollEvent Occurs`. Depending on what number is rolled, a `Hex` with that number
token will produce and update the relevant player's inventory. If the active player's inventory is updated they will
be notified.

1 <- (user's entered character to begin action)
Breanna rolled a 5.
Breanna received 2 Wood.
Resources: 1 Grain, 5 Wood, 4 Wool
Red Player Breanna’s Turn Ends

If the user chooses to play a development card, a pop-up will ask them what card they wish to play as such:
2
Playable Cards:
1. Victory Point Card

Once the user makes there selection they will be routed to the DevelopmentController and View.

If the user selects 3, given that we are in gameplay, the board might look like this:

3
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
-	Red: 
-	Orange:

### `GameTableView` User Story 3
There are 3 users and the game is in free play.  The Orange player has already rolled their dice and has the full action
menu available.

Orange Player Daniel’s Turn
Inventory:
- Resources: 1 Grain, 3 Wood, 4 Wool
- Development:
Actions to Take (type number hit Enter):

1. Build
2. Play Development Card
3. Purchase Items 
4. Trade 
5. View Board

None of these actions are within the domain of the GameTableView, except for a display option for playing a dev card
that the view has to get the type of card being play so its corresponding event can be made.

## `PlacementView`
### `PlacementView` User Story 1
Blue player has selected to build.

Blue Player Anthony is Building
Inventory:
- Pieces: 1 Road, 1 City
Enter what piece to place or view board:
1. City
2. Road
3. Settlement
4. View Board 
5. Exit Build

The player selects to place a piece that they have in their inventory. The board is displayed and they are prompted to
enter where they want to place the piece. Note that there are multiple ways to implement this, so we can discuss
alternative displays, for example only showing valid build spots.

1
   A B C D E F G H I J K
1        *   *   *
2      *   b   *   *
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
-	Red:
-	Orange:

Enter where to place piece:

The player can only build on E2. If they select any other spot, an error is displayed and they are reprompted.

C1
Not a valid spot for a City.

A B C D E F G H I J K
1        *   *   *
2      *   b   *   *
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
-	Red: 
-	Orange:

Enter where to place City:

If the user selects the correct spot, the updated board and a success messaged are displayed.

E2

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
-	Red: 
-	Orange:

Blue Player Anthony placed a City on E2.

### `PlacementView` User Story 2
Red player has selected to build.

Red Player Breanna is Building
Inventory:
- Pieces:
  Enter what piece to place or view board:
1. City
2. Road
3. Settlement
4. View Board
5. Exit Build

The player has no pieces in their inventory. If they select a piece to place, an error will be displayed.

1
No Cities in inventory.

They can still successfully view the board or route back to `GameTableView` with the exit selection.


### `PlacementView` User Story 3
Orange player has selected to build.

Orange Player Daniel is Building
Inventory:
- Pieces: 1 Road
  Enter what piece to place or view board:
1. City
2. Road
3. Settlement
4. View Board
5. Exit Build

The player selects to build a Road. The board is displayed and they are prompted to enter two points where the road 
should lie.

2
   A B C D E F G H I J K
1        *   *   *
2      *   b   *   *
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
-	Red: 
-	Orange:

Enter where to place Road (format: D1, E2):

If they enter a single point or invalid place for their road to be, an error message will populate and the prompt will 
be redisplayed.

E2
Invalid coordinate pair.

   A B C D E F G H I J K
1        *   *   *
2      *   b   *   *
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
-	Red:
-	Orange:

Enter where to place Road (format: D1, E2):

If they selected a correct pair, the road display at the bottom of the board will update. With a success message.

B5, C6

   A B C D E F G H I J K
1        *   *   *
2      *   b   *   *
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
-	Red:
-	Orange: (B5, C6)

Orange Player Daniel place a Road on (B5, C6).

## `DevelopmentView`
### `DevelopmentView` User Story 1
Red player has requested to play a Victory Point Card. The `DevelopmentView` should bring up a specified prompt player a 
Victory Point Card.

Enter the number of VP Cards to play:

Should the number of cards not get them to the correct number of points to win, an error will be displayed. Otherwise:

2
Anthony played 2 Victory Point Cards.

In this case, the view should route back to GameTableController to display the win.

### `DevelopmentView` User Story 2
Blue player has requested to play a Monopoly Card. The `DevelopmentView` should bring up a specified prompt player a
Monopoly Card.

Enter the resource type to take from other players:
1. Brick
2. Grain 
3. Lumber 
4. Ore 
5. Wool

1

Breanna has taken all other players Brick.
Breanna received 10 Brick.
Resources: 10 Brick, 1 Grain, 5 Wood, 4 Wool

### `DevelopmentView` User Story 3
Orange player has requested to play a Year of Plenty Card. The `DevelopmentView` should bring up a specified prompt player a
Year of Plenty Card .

Enter the resource type to take from supply:
1. Brick
2. Grain
3. Lumber
4. Ore
5. Wool

3

Daniel received 2 Brick.
Resources: 3 Brick, 4 Grain, 2 Lumber, 1 Ore

If supply does not have enough to give, an error is displayed and the player is asked to reselect.

2

Not enough Grain resources.

Enter the resource type to take from supply:
1. Brick
2. Grain
3. Lumber
4. Ore
5. Wool









