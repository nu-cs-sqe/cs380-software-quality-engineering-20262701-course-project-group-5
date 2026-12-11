package catan.game_table.ui;

import catan.game_table.domain.*;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.controllers.LobbyController;
import catan.game_table.ui.views.GameTableView;
import catan.game_table.ui.views.LobbyView;

import java.util.List;

public class Main  {
  public static void main(String[] args) {
      Main game = new Main();
      LobbyView lobbyView = new LobbyView();
      LobbyController lobbyController = new LobbyController(lobbyView, game::startMatch);
      lobbyController.start();
    }

    private void startMatch(List<PlayerData> players) {
      GameTableView gameTableView = new GameTableView();
      gameTableView.displayDevCardOptions(List.of(DevelopmentType.MONOPOLY, DevelopmentType.VICTORY_POINT, DevelopmentType.YEAR_OF_PLENTY));
  }
}