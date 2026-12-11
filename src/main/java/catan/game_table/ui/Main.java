package catan.game_table.ui;

import catan.game_table.domain.*;
import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.bank.BankResourceDistributor;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.*;
import catan.game_table.ui.controllers.GameTableController;
import catan.game_table.ui.controllers.LobbyController;
import catan.game_table.ui.views.GameTableView;
import catan.game_table.ui.views.LobbyView;

import java.util.List;
import java.util.Map;
import java.util.Set;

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
      GameTableView gameTableView = new GameTableView();
        PlayerInventory playerInventory = new PlayerInventory(List.of(), List.of(new WoolResourceStack(3), new BrickResourceStack(4), new LumberResourceStack(2), new GrainResourceStack(8), new OreResourceStack(1)), List.of(DevelopmentType.MONOPOLY, DevelopmentType.VICTORY_POINT, DevelopmentType.YEAR_OF_PLENTY));
        GamePlayer gamePlayer = new GamePlayer(players.getFirst(), playerInventory);
      gameTableView.refresh(gamePlayer);
  }
}