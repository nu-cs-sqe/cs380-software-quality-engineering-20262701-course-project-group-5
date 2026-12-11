package catan.game_table.domain;

import catan.game_table.domain.board.GameBoard;

public class GameTableHolder {
    protected GameBoard gameBoard;
    protected Dice dice;

    public GameTableHolder(GameBoard gameBoard, Dice dice) {
        this.gameBoard = gameBoard;
        this.dice = dice;
    }

    public Dice getDice() {
        return dice;
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }
}
