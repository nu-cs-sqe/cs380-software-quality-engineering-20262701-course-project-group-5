package catan.game_table.domain;

import java.util.List;

public class PlayerTurnQueue {
    private final List<Color> players;
    private Color currentPlayer;
    public PlayerTurnQueue(List<Color> players) {
        this.players = players;
        currentPlayer = players.getFirst();
    }

    public Color getCurrentPlayer() {
        return currentPlayer;
    }
}
