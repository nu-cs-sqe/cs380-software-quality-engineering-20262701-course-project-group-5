package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.views.LobbyView;

import java.util.ArrayList;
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

    void onPlayerStart() {
        int playerCount = validatePlayerCount();
        List<Color> playerColorList = lobbyView.getColorList(playerCount);
        List<String> playerNameList = validatePlayerName(playerColorList);
        List<PlayerData> playerDataList = new ArrayList<>(List.of());
        for(int i = 0; i < playerNameList.size(); i++) {
            PlayerData playerData = new PlayerData(playerColorList.get(i), playerNameList.get(i));
            playerDataList.add(playerData);
        }
        startMatch.accept(playerDataList);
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

    public List<String> validatePlayerName(List<Color> colorList) {
      List<String> namesList = new java.util.ArrayList<>(List.of());
      for(Color color : colorList) {
          String playerName = lobbyView.chooseName(color);
          while (playerName.isBlank()) {
            lobbyView.showError("Please enter at least 1 character");
            playerName = lobbyView.chooseName(color);
          }
          namesList.add(playerName);
      }
      return namesList;
    }
}
