package catan.game_table.ui.controllers;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.ui.views.LobbyView;

public class LobbyController {
  public final LobbyView lobbyView;
    
  public LobbyController(LobbyView lobbyView) {
      this.lobbyView = lobbyView;
  }

  protected void updateWithoutEvent() {
      lobbyView.show();
  }

    public boolean canHandleEventType(Event event) {
      return event.getClass() == StartGameEvent.class;
    }

    public void startHandlingEvent() {
      lobbyView.show();
    }
}
