package catan.game_table.domain.piece;

public abstract class Piece {
  protected final PieceData pieceData;

  public Piece(PieceData data) {
    this.pieceData = data;
  }

  public PieceData getPieceData() {
    return this.pieceData;
  }
}
