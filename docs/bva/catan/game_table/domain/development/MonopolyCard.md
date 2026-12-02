# Class MonopolyCard
Classpath: catan.game_table.domain.development.MonopolyCard

## `public class Monopoly acrd`

Helper class to help deal with development card logic, inherits `Development`

### `public monopolize(type : Class<? extends ResourceStack>, actor: Color, playerInventories : Map<Color, PlayerInventory>)`: void

Gets all of the resources of the specified type from every player, and puts them in the hand of the player who played
this card

### `package private finishEffect()`: void

Called by `DevelopmentHelper` to signal that this card is done

### `public canBePlayed(turnState: TurnState)`: boolean

Returns whether the card can be

### `public getType()`: DevelopmentType

Returns the card development type

## Boundary Value Analysis