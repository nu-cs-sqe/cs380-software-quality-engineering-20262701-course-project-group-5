package catan.game_table.domain.events;

import catan.game_table.domain.Color;
import catan.game_table.domain.piece.Piece;

public class PlacementEvent extends Event {

    public PlacementEvent(Piece piece, Color playerColor) {}
}
