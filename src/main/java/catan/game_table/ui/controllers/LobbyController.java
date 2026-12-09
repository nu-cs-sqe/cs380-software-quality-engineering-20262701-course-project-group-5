package catan.game_table.ui.controllers;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.views.LobbyView;

import java.util.List;
import java.util.function.Consumer;

public class LobbyController {
  public final LobbyView lobbyView;
  private final Consumer<List<PlayerData>> startMatch;
    
  public LobbyController(LobbyView lobbyView, Consumer<List<PlayerData>> startMatch) {
      this.lobbyView = lobbyView;
      this.startMatch = startMatch;
  }

  protected void start() {
      lobbyView.show();
  }

    public int validatePlayerCount() {
      String playerNum = lobbyView.choosePlayerCount();
      return Integer.parseInt(playerNum);
    }
}
