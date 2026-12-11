package catan.game_table.domain.events;

import catan.game_table.domain.Color;

public class FreePlayEvent extends Event {

    private final Color color;
    public FreePlayEvent(Color playerColor) {
        this.color = playerColor;
    }

    public Color getColor() {
        return this.color;
    }

}
