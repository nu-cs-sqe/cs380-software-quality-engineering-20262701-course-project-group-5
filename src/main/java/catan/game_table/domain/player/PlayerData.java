package catan.game_table.domain.player;

import catan.game_table.domain.Color;

public record PlayerData(Color color, String name) {
    public Color getColor() {
        return color;
    }
    public String getString() {
        return name;
    }
}
