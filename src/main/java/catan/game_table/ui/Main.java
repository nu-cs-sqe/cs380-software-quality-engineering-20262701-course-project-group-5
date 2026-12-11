package catan.game_table.ui;

import catan.game_table.domain.*;
import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.bank.BankResourceDistributor;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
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
      Map<Color, GamePlayer> playerMap = Map.of();
      for(PlayerData player: players) {
        Color playerColor = player.getColor();
        playersColors.add(playerColor);
        GamePlayer gamePlayer = new GamePlayer(player, new PlayerInventory(startingPieces(playerColor), List.of(), List.of()));
        playerMap.put(playerColor, gamePlayer);
      }
        GameTableController gameTableController = getGameTableController(playersColors, playerMap);
        gameTableController.updateWithoutEvent();
    }

    private static GameTableController getGameTableController(List<Color> playersColors, Map<Color, GamePlayer> playerMap) {
        PlayerTurnQueue playerTurnQueue = new PlayerTurnQueue(playersColors);
        GameSession gameSession = new GameSession(playerMap, playerTurnQueue);
        GameTableView gameTableView = new GameTableView();
        GameBoard gameBoard = new GameBoard(Set.of(), Set.of(), Set.of());
        Dice dice = new Dice();
        Bank bank = new Bank(List.of());
        GameTableHolder gameTableHolder = new GameTableHolder(gameBoard, dice, bank);
        return new GameTableController(gameTableView, gameSession, gameTableHolder);
    }

    private List<Piece> startingPieces(Color playerColor) {
      Road road = new Road(new PieceData(playerColor, PieceType.ROAD));
      ScoreTracker scoreTracker = new ScoreTracker();
      BankResourceDistributor bankResourceDistributor = new BankResourceDistributor();
      Settlement settlement = new Settlement(new PieceData(playerColor, PieceType.SETTLEMENT), bankResourceDistributor, scoreTracker);
      return List.of(road, road, settlement, settlement);
    }
}