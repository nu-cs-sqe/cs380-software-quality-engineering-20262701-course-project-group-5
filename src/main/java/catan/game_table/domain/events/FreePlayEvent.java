package catan.game_table.domain.events;

import catan.game_table.domain.Color;

import java.util.Objects;

public class FreePlayEvent extends Event {

    private final Color color;
    public FreePlayEvent(Color playerColor) {
        this.color = playerColor;
    }

    public Color getColor() {
        return this.color;
    }


    // for testing purposes
    // because some functions get passed in new free play events
    // and those need to be compared and stuff
    @Override
    public boolean equals(Object o) {
        try {
            FreePlayEvent other = (FreePlayEvent) o;
            return this.color == other.getColor();
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.getClass(), this.color);
    }
}
