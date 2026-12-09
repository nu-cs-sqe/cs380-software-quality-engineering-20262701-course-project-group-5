package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.views.LobbyView;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class LobbyController {
  private final LobbyView lobbyView;
  private final Consumer<List<PlayerData>> startMatch;

  public LobbyController(
          LobbyView lobbyView,
          Consumer<List<PlayerData>> startMatch
  ) {
    this.lobbyView = lobbyView;
    this.startMatch = startMatch;

    this.lobbyView.setOnStart(this::onPlayerStart);
  }

  public void start() {
    lobbyView.show();
  }

  private void onPlayerStart() {
    int playerCount = validatePlayerCount();
    List<Color> playerColorList = lobbyView.getColorList(playerCount);
    List<String> playerNameList = validatePlayerNames(playerColorList);
    List<PlayerData> playerDataList = new ArrayList<>(List.of());
    for(int i = 0; i < playerNameList.size(); i++) {
      PlayerData playerData = new PlayerData(playerColorList.get(i), playerNameList.get(i));
      playerDataList.add(playerData);
    }
    startMatch.accept(playerDataList);
  }

  private List<String> validatePlayerNames(List<Color> playerColorList) {
    List<String> namesList = new ArrayList<>(List.of());
    for (Color color : playerColorList) {
      String playerName = lobbyView.chooseName(color);
      while (playerName.isBlank()) {
          lobbyView.showError("Please enter at least 1 character");
          playerName = lobbyView.chooseName(color);
      }
      namesList.add(playerName);
    }
    return namesList;
  }

  private int validatePlayerCount () {
    while(true) {
      String playerNum = lobbyView.choosePlayerCount();
      try {
        int playerCount = Integer.parseInt(playerNum);
        if (playerCount == 4 || playerCount == 3) {
          return playerCount;
        }
      }
      catch (NumberFormatException e) {
        lobbyView.showError(e.getMessage());
      }
      lobbyView.showError("Please enter the number 3 or 4.");
    }
  }
}
