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
    }

    public final void update() {
        updateWithoutEvent();
        Event currentEvent = gameSession.peekCurrentEvent();
        if (isEventBeingHandled()) {
            return;
        }
        if (canHandleEventType(currentEvent)) {
            declareHandlingEvent(currentEvent);
            startHandlingEvent();
        }
    }

    public boolean isEventBeingHandled() {
        return handledEvent.isPresent();
    }

    protected void updateWithoutEvent() {
    }

    protected abstract boolean canHandleEventType(Event event);

    protected abstract void startHandlingEvent();

    protected final void finishHandlingEvent() {
        gameSession.completeCurrentEvent();
        handledEvent = Optional.empty();
    }

    private void declareHandlingEvent(Event event) {
        handledEvent = Optional.of(event);
        gameSession.beginCurrentEvent(this);
    }

}
