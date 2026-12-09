package catan.game_table.domain;

import catan.game_table.domain.events.Event;

public abstract class GameController {
    protected void updateWithoutEvent() {
    }

    protected abstract boolean canHandleEventType(Event event);
}
