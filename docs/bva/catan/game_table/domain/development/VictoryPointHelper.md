# Class VictoryPOintHelper
Classpath: catan.game_table.domain.development.VictoryPOintHelper

## `public class VictoryPOintHelper`

Helper class to help deal with development card logic. Inherits from `DevelopmentHelper`

### `public canPlayCards(player: Color, turnState: turnState, amount: int)`: boolean

Overrides `DevelopmentHelper#canPlayCard`. Checks whether the player's victory point totals + `AMOUNT` is greater than the victory threshold


## Boundary-Value Analysis