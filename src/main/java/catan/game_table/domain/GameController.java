package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.mvc_util.Observer;

import java.util.Optional;

public abstract class GameController implements Observer {
    protected final GameSession gameSession;
    protected Optional<Event> handledEvent;
    private Event lastHandledEvent;

    protected GameController(GameSession gameSession) {
        this.gameSession = gameSession;
        this.handledEvent = Optional.empty();
    }

    public final void update() {
        updateWithoutEvent();
        Event currentEvent = gameSession.peekCurrentEvent();
        if (isEventBeingHandled() || alreadyHandledEvent(currentEvent)) {
            return;
        }
        if (canHandleEventType(currentEvent)) {
            declareHandlingEvent(currentEvent);
            startHandlingEvent();
        }
    }

    public final boolean isEventBeingHandled() {
        return handledEvent.isPresent();
    }

    protected void updateWithoutEvent() {
    }

    protected abstract boolean canHandleEventType(Event event);

    protected abstract void startHandlingEvent();

    protected final void finishHandlingEvent() {
        if (!isEventBeingHandled()) {
            throw new IllegalStateException();
        }
        gameSession.completeCurrentEvent(this);
        handledEvent = Optional.empty();
    }

    private void declareHandlingEvent(Event event) {
        handledEvent = Optional.of(event);
        lastHandledEvent = event;
        gameSession.beginCurrentEvent(this);
    }

    private boolean alreadyHandledEvent(Event event) {
        return lastHandledEvent == event;
    }

}
