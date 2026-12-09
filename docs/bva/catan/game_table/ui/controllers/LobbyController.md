# Class LobbyController

Classpath: catan.game_table.ui.controllers.LobbyController

## `public class LobbyController`

The `LobbyController` links the `LobbyView` and `Main`. The controller is passed a callback to `Main` such that when
all the relevant information to start the game is gathered in the view and validated by the controller, it can be
passed back to a function in `Main` to build the `GameSession` and start the game.

### `public LobbyController(LobbyView lobbyView, Consumer<List<PlayerData>> startMatch)`
The constructor take in a `LobbyView` and assigns it to local private fields so that
the event driven methods can access their relevant data as players enter information. It also
takes in a callback to `Main` so that the game can be set up with the gathered info after
players enter it. Within the constructor a callback to `LobbyController` is set within `LobbyView`
to allow the controller to know when a user begins the game.

### `protected void start()`
Calls `LobbyView:show` to produce a pop-up to communicate to players what the game is and prompt them to
hit enter to start which will trigger a callback to the controller.

### `private void onPlayerStart()`
A callback method for the corresponding view when users begins the game. Takes input for the number of players
and their names and colors via validation methods in the controller or directly from the view. Using the input
information, then builds a list of `PlayerData` to pass into a callback to `Main` to being the game.

### `private List<String> validatePlayerNames(List<Color> playerColorList)`
Given a list of colors with the size of the count of players, constructs a list of names by calling to
`LobbyView:chooseName` with a color and then parsing the name or reprompting the user as needed.

### `private int validatePlayerCount()`
Prompts the user to enter the number of players by calling `LobbyView:choosePlayerCount`. Parses the returned string and
if the value is a letter, displays a NumberFormatException message and reprompts the player. If they return a number
that's not 3 or 4, they are also reprompted with a message noting the value needs to be one of those numbers. And if they
enter a valid value, the number is returned.

### Method under test: `start()`

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | state of: `LobbyView` | `LobbyView::show` is called | :white_check_mark: |


## Method under test: `private int validatePlayerCount()`

**Step 1: Inputs / outputs**

| Inputs | Outputs |
|--------|---------|
| state of: player input | either the value 3 or 4 |

**Step 2: Data types**

| Variable | Type |
|----------|------|
| Input   | Cases |
| Output  | Cases |

**Step 3: Concrete values**

| Variable | Values |
|---|---|
| Input | input a valid number (3 or 4), input an invalid number, input a non-number character |
| Output | 3, 4 |

**Step 4: Each choice**

|              | Input | Expected output | Implemented? |
|--------------|-------|-----------------|--------------|
| Test Case 1  | player input: 3  | 3 | :x: |
| Test Case 2  | player input: 2  | user is reprompted with | :x: |