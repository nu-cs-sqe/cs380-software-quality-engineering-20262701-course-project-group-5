package catan.game_table.ui.controllers;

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
      while(true) {
          String playerNum = lobbyView.choosePlayerCount();
          try {
              int playerCount = Integer.parseInt(playerNum);
              if (playerCount == 3 || playerCount == 4) {
                  return playerCount;
              }
          } catch (NumberFormatException e) {
              lobbyView.showError(e.getMessage());
          }
          lobbyView.showError("Invalid entry, please enter 3 or 4.");
      }

    }
}
