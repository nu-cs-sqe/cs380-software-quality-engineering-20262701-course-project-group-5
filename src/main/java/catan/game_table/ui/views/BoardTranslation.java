package catan.game_table.ui.views;

import catan.game_table.domain.board.GameBoard;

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
}
