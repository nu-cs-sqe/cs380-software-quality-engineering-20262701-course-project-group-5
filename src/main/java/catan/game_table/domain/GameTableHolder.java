package catan.game_table.domain;

import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.board.GameBoard;

public class GameTableHolder {
    private GameBoard gameBoard;
    private Dice dice;
    private Bank bank;

    public GameTableHolder(GameBoard gameBoard, Dice dice, Bank bank) {
        this.gameBoard = gameBoard;
        this.bank = bank;
        this.dice = dice;
    }

    public Dice getDice() {
        return dice;
    }

    public GameBoard getGameBoard() {
        return gameBoard;
    }
}
