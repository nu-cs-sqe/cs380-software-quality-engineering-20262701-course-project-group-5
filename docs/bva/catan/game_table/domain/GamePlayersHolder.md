# Interface GamePlayersHolder

Classpath: catan.game_table.domain.GamePlayersHolder

All known implementing classes: `GameSession`

## `public interface GamePlayersHolder`

This interface should be implemented by classes that store game session player data using `GamePlayer` objects mapped by
`Color`. This interface exposes only getters for player data.

### `public GamePlayer getPlayerWithColor(Color color)`

Should return the `GamePlayer` corresponding to `color`.

### `public Map<Color, GamePlayer> getPlayers()`

Should return a map corresponding to all players stored in the session.