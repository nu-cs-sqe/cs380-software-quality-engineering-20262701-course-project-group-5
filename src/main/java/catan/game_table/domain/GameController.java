package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.match_model.GameSession;

import java.util.Optional;

public abstract class GameController {
  protected final GameSession gameSession;
  protected Optional<Event> handledEvent;

  protected GameController(GameSession gameSession) {
    this.gameSession = gameSession;
  }

  public final void update() {
    Event currentEvent = gameSession.peekCurrentEvent();
    handledEvent = Optional.of(currentEvent);
    startHandlingEvent();
  }

  protected void updateWithoutEvent() {
  }
  protected abstract boolean canHandleEventType(Event event);

  protected void declareHandlingEvent(Event event) {
    this.handledEvent = Optional.of(event);
  }

  protected abstract void startHandlingEvent();

  protected final void finishHandlingEvent() {
    this.handledEvent = Optional.empty();
  }

  public boolean isEventBeingHandled() {
    return this.handledEvent.isPresent();
  }
}
