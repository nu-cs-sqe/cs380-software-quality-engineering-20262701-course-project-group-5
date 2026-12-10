# Class LongestRoadHelper

Classpath: `catan.game_table.domain.award.LongestRoadHelper`

## `public class LongestRoadHelper`

Handles calculation of the Longest Road award according to Catan rules.

### `public LongestRoadHelper(GameBoard gameBoard, GamePlayersHolder players)`

Constructs a `LongestRoadHelper` object.

### `public void updateLongestRoad()`

Based on the state of the stored `GameBoard` instance and which player might already have the longest road award,
calculates which player should be given the longest road, and updates the `GamePlayer`s via the stored map.

## Boundary-Value Analysis

### Test: `public void updateLongestRoad()`

|             | Inputs                                                                                                   | Expected output                                                                  | Implemented?       |
|-------------|----------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------|--------------------|
| Test Case 1 | Nobody has the longest road award, and the players have routes of length 4                               | Nothing changes                                                                  | :white_check_mark: |
| Test Case 2 | Nobody has the longest road award, and one player has a route of length 5                                | `addAward` is called on the corresponding `GamePlayer` with a `LongestRoadAward` | :white_check_mark: |
| Test Case 3 | A player has the longest road award with route length 5, and a different player gets a route of length 5 | Nothing changes                                                                  | :white_check_mark: |
| Test Case 4 | A player has the longest road award with route length 5, and the same player gets a route of length 6    | `addAward` is called on the corresponding `GamePlayer` with a `LongestRoadAward` | :white_check_mark: |
