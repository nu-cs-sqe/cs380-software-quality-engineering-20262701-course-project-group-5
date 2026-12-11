package catan.game_table.ui;

import catan.game_table.domain.*;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.controllers.LobbyController;
import catan.game_table.ui.views.LobbyView;

import java.util.List;
import java.util.Map;

public class Main  {
  public static void main(String[] args) {
      Main game = new Main();
      LobbyView lobbyView = new LobbyView();
      LobbyController lobbyController = new LobbyController(lobbyView, game::startMatch);
      lobbyController.start();
    }

    private void startMatch(List<PlayerData> players) {
      List<Color> playersColors = new java.util.ArrayList<>(List.of());
      Map<Color, GamePlayer> playerMap = new java.util.HashMap<>(Map.of());
  }
}