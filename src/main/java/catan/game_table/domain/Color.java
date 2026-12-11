package catan.game_table.domain;

public enum Color {
    NONE("None"),
    RED("Red"),
    BLUE("Blue"),
    WHITE("White"),
    ORANGE("Orange");

    private final String name;

    Color(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
