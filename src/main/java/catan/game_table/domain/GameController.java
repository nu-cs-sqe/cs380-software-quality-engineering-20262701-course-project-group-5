package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.mvc_util.Observer;

import java.util.Optional;

public abstract class GameController implements Observer {
    protected final GameSession gameSession;
    protected Optional<Event> handledEvent;

    protected GameController(GameSession gameSession) {
        this.gameSession = gameSession;
        this.handledEvent = Optional.empty();
        this.gameSession.addObserver(this);
    }

    public final void update() {
        Event currentEvent = gameSession.peekCurrentEvent();
        handledEvent = Optional.of(currentEvent);
        startHandlingEvent();
    }

    public boolean isEventBeingHandled() {
        return handledEvent.isPresent();
    }

    protected void updateWithoutEvent() {
    }

    protected abstract boolean canHandleEventType(Event event);

    protected abstract void startHandlingEvent();

    protected final void finishHandlingEvent() {
        gameSession.completeCurrentEvent(this);
        handledEvent = Optional.empty();
    }
}
