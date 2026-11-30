package catan.game_table.ui.controllers;

import catan.game_table.domain.match_model.GameSession;
import catan.game_table.domain.match_model.GameSetup;
import catan.game_table.domain.models.LobbyModel;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.GameScreenFactory;
import catan.game_table.ui.ViewRouter;
import catan.game_table.ui.views.LobbyView;
import java.util.List;
import java.util.ResourceBundle;
import javafx.scene.Scene;
import javafx.util.Pair;

public class LobbyController {
  public LobbyView lobbyView;
  public LobbyModel lobbyModel;
  private ViewRouter viewRouter;
  private GameSetup gameSetup;
  private GameScreenFactory gameScreenFactory;

  public LobbyController(LobbyView lobbyView, LobbyModel lobbyModel, ViewRouter viewRouter,
                         GameSetup gameSetup, GameScreenFactory gameScreenFactory) {
    this.lobbyView = lobbyView;
    this.lobbyModel = lobbyModel;
    this.viewRouter = viewRouter;
    this.gameSetup = gameSetup;
    this.gameScreenFactory = gameScreenFactory;
  }

  void onStart(List<PlayerData> players) {
    GameSession session;
    try {
      session = gameSetup.createGame(players);
    } catch (IllegalArgumentException error) {
      lobbyView.showError(error.getMessage());
      return;
    }
    Scene gameScene = gameScreenFactory.create(session);
    viewRouter.show(gameScene);
  }

  void onPlayerDataEntry() {
    List<Pair<String, String>> rawPlayerData = lobbyView.getRawPlayerDataInputs();
    lobbyModel.capturePlayerDataFromInputs(rawPlayerData);
  }

  void onLanguageToggled() {
    ResourceBundle resourceBundle = lobbyModel.getResourceBundle();
    lobbyView.updateDisplay(resourceBundle);
  }
}
