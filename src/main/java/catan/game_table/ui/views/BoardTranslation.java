package catan.game_table.ui.views;

import catan.game_table.domain.board.Edge;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.board.Vertex;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.PieceType;
import catan.game_table.domain.Color;
import catan.game_table.domain.piece.Robber;

import java.util.List;
import java.util.Map;

public class BoardTranslation {
    public BoardTranslation(GameBoard gameBoard) {
        
    }

    public void printBoard() {
        // call the functions below in order
    }

    // create base print out, hardcoding values
    private String[][] baseBoard() {
        // this will be 13 * 25 ie current board in CLI plus 1 column for harbor as edge
        return new String[][]{{"*", " "}, {"*", " "}};
    }

    // set vertices with pieces to reflect color and piece type
    private String[][] markPieces(String[] baseBoard) {
        return new String[][]{{"*", " "}, {"*", " "}};
    }

    // set vertices with pieces to reflect color and piece type
    private void printRoads(GameBoard gameBoard) {
    }

    private String vertexToString(Vertex vertex){
        List<Piece> piecesHere = vertex.getPieces();

        if(piecesHere.isEmpty()){
            return "*";
        }

        Piece boardPiece = new Robber();
        for(Piece aPiece : piecesHere){
            if (aPiece.getPieceData().type == PieceType.SETTLEMENT || aPiece.getPieceData().type == PieceType.CITY){
                boardPiece = aPiece;
            }
        }

        if (boardPiece.getClass() == Robber.class){
            return "*";
        }

        String pieceString;
        if (boardPiece.getPieceData().type == PieceType.SETTLEMENT){
            if (boardPiece.getPieceData().color == Color.RED){
                pieceString = "r";
            }
            else if (boardPiece.getPieceData().color == Color.ORANGE){
                pieceString = "o";
            }
            else if (boardPiece.getPieceData().color == Color.BLUE){
                pieceString = "b";
            }
            else{
                pieceString = "w";
            }
        }
        else{
            if (boardPiece.getPieceData().color == Color.RED){
                pieceString = "R";
            }
            else if (boardPiece.getPieceData().color == Color.ORANGE){
                pieceString = "O";
            }
            else if (boardPiece.getPieceData().color == Color.BLUE){
                pieceString = "B";
            }
            else{
                pieceString = "W";
            }
        }

        return String.format(escapeStrings.get(boardPiece.getPieceData().color), pieceString, ansiReset);
    }

    private String edgeToString(Edge edge, edgeDirection direction) {
        String edgeString = "--";

        if (direction == edgeDirection.UP){
            edgeString = "/";
        }
        else if (direction == edgeDirection.DOWN) {
            edgeString = "\\";
        }

        Piece boardRoad = new Robber();
        for(Piece aPiece : edge.getPieces()){
            if (aPiece.getPieceData().type == PieceType.ROAD){
                boardRoad = aPiece;
            }
        }

        if (boardRoad.getClass() == Robber.class){
            return edgeString;
        }

        return String.format(escapeStrings.get(boardRoad.getPieceData().color), edgeString, ansiReset);
    }

    private enum edgeDirection{
        UP,
        DOWN,
        ACROSS
    }

    private final Map<Color, String> escapeStrings = Map.of(
            Color.RED, "\033[41m",
            Color.ORANGE, "\033[43m",
            Color.BLUE, "\033[44m",
            Color.WHITE, "\033[107m",
            Color.NONE, "\033[0m"
    );

    private static final String ansiReset = "\033[0m";

    private static final String tilingExample =
            "      \\    / \n" +
            "   3W  *--*  \n" +
            "      /    \\ \n" +
            "  *--*  3B  *";
}