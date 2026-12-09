package catan.game_table.domain;

import catan.game_table.domain.events.Event;

import java.util.Optional;

public abstract class GameController {
    protected Optional<Event> handledEvent;

    public final void update() {
    }

    protected void updateWithoutEvent() {
    }

    protected abstract boolean canHandleEventType(Event event);

    protected abstract void startHandlingEvent();
}
