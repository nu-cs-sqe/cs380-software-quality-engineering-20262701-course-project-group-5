# Class VictoryPointHelper
Classpath: catan.game_table.domain.development.VictoryPOintHelper

## `public class VictoryPointHelper`

Helper class to help deal with development card logic. Inherits from `DevelopmentHelper`

### `public canPlayCards(player: Color, turnState: turnState, amount: int)`: boolean

Overrides `DevelopmentHelper#canPlayCard`. Checks whether the player's victory point totals + `AMOUNT` is greater than or equal to the victory threshold


## Boundary-Value Analysis