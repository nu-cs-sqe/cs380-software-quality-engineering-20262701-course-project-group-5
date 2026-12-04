package catan.game_table.domain.piece;

import catan.game_table.domain.Color;

import java.util.Locale;

public abstract class Piece {
  protected final PieceData data;

  public Piece() {
    this.data = new PieceData(
            Color.NONE,
            PieceType.valueOf(getClass().getSimpleName().toUpperCase(Locale.ROOT)));
  }

  public Piece(PieceData data) {
    this.data = data;
  }

  public PieceData getPieceData() {
    return data;
  }
}
