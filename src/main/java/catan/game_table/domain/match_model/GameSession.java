package catan.game_table.domain.match_model;

import catan.game_table.domain.Color;
import catan.game_table.domain.events.Event;

public class GameSession {
  public GameSession() {
  }

  public Color getCurrentPlayer() {
    return Color.NONE;
  }

  public void queueLaterEvent(Event event) {
  }

  public void completeCurrentEvent() {
  }
}
