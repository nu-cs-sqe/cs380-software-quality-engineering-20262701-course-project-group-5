package catan.game_table.domain.events;

import catan.game_table.domain.Color;

public class WinEvent extends Event {
    private final Color playerColor;

    public WinEvent(Color playerColor) {
        this.playerColor = playerColor;
    }

    public Color getColor() {
        return this.playerColor;
    }
}
