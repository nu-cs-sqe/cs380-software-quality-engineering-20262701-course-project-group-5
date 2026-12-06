package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.match_model.GameSession;

import java.util.Optional;

public abstract class GameController {
  protected final GameSession gameSession;
  protected Optional<Event> handledEvent;
  private boolean isEventBeingHandled;

  protected GameController(GameSession gameSession) {
    this.gameSession = gameSession;
  }

  protected void updateWithoutEvent() {
  }

  protected abstract boolean canHandleEventType(Event event);

  public void declareHandlingEvent(Event event) {
    this.handledEvent = Optional.of(event);
  }

  protected abstract void startHandlingEvent();

  protected final void finishHandlingEvent() {
    this.isEventBeingHandled = false;
  }

  public boolean getIsEventBeingHandled() {
    return this.isEventBeingHandled;
  }
}
