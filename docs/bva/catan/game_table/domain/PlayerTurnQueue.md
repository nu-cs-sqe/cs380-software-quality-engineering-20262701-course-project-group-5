# Class PlayerTurnQueue

Classpath: catan.game_table.domain.PlayerTurnQueue

## `public class PlayerTurnQueue`

Class for holding data about the current player's turn and turn order for a Catan game.

### `public PlayerTurnQueue(players : List<Color>)`

Constructs a `PlayerTurnQueue` with a turn order defined by the order of colors in `players`. The initial current player
will be the first color in the list.

### `public Color getCurrentPlayerColor()`

Returns the `Color` corresponding to the current player in the turn queue.

### `public void advanceToNextPlayer()`

Advances the turn queue to the next player in the defined order.

## Boundary-Value Analysis

### Test: `public Color getCurrentPlayerColor()`

|             | State of the System                                                        | Expected output | Implemented? |
|-------------|----------------------------------------------------------------------------|-----------------|--------------|
| Test Case 1 | The `PlayerTurnQueue` is constructed with an initial list [`RED`]          | `RED`           | :white_check_mark:          |
| Test Case 2 | The `PlayerTurnQueue` is constructed with an initial list [`RED`, `WHITE`] | `RED`           | ::white_check_mark:          |

### Test: `public void advanceToNextPlayer()`

Note: An implementation of `getCurrentPlayerColor` is required.

|             | State of the System                                                                       | Expected output                         | Implemented? |
|-------------|-------------------------------------------------------------------------------------------|-----------------------------------------|--------------|
| Test Case 1 | The `PlayerTurnQueue` is constructed with an initial list [`RED`]. Called once.           | `getCurrentPlayerColor` returns `RED`   | :white_check_mark:          |
| Test Case 2 | The `PlayerTurnQueue` is constructed with an initial list [`RED`, `WHITE`]. Called once.  | `getCurrentPlayerColor` returns `WHITE` | :white_check_mark:          |
| Test Case 3 | The `PlayerTurnQueue` is constructed with an initial list [`RED`, `WHITE`]. Called twice. | `getCurrentPlayerColor` returns `RED`   | :white_check_mark:          |