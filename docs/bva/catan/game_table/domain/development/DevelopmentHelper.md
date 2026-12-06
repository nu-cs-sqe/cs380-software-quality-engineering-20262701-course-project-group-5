# Class DevelopmentHelper
Classpath: catan.game_table.domain.development.DevelopmentHelper

## `public class DevelopmentHelper`

Helper class to help deal with development card logic

### `public DevelopmentHelper(inventories: Map<Color, GamePlayer>)`

Constructor, takes in player inventories to edit later

### `public playCards(player: Color, amount: int)`: void

Plays `amount` amount of cards of the same type

### `public canPlayCards(player: Color, turnState: turnState, amount: int)`: boolean

Returns whether a number of cards can be played this turn. By default it only allows one card at a time, and only on turnState `ACTION`

### `public removeCardFromInventory(player: Color, card: DevelopmentType)`: void

Removes a card from the player inventory after it is played. Only to be called after the event of each card is successfully completed

## Boundary-Value Analysis