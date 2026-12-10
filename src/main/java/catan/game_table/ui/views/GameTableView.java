package catan.game_table.ui.views;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePhase;
import catan.game_table.domain.player.PlayerData;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

public class GameTableView {
  private ResourceBundle messages;
  private static final Locale ENGLISH = Locale.forLanguageTag("en");
  private static final String BUNDLE_NAME = "messages";
  private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
  private Runnable onActionChoice;

  public GameTableView() {
    messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
  }

  public void show(PlayerData playerData) {
    final String playerTurnMessage = messages.getString("playerTurnMessage");
    Color playerColor = playerData.color();
    String playerName = playerData.name();
    System.out.println(playerColor.toString() + " " + playerName + playerTurnMessage);
    refresh();
  }

  public void setonActionChoice(Runnable onActionChoice) {
    this.onActionChoice = onActionChoice;
  }

  public void displayActionOptions(GamePhase gamePhase) {
    if(gamePhase == GamePhase.SETUP) {
      final String setupActionOptions = messages.getString("setupActionOptions");
      System.out.println(setupActionOptions);
    }
    else {
      final String regularActionOptions = messages.getString("regularActionOptions");
      System.out.println(regularActionOptions);
    }
    String userInput = scanner.nextLine();
    onActionChoice.run();
  }

  public void displayDiceRoll(Color color, int rolledNum) {
    System.out.println(color.toString() + "Player rolled" + rolledNum);
  }

  public void refresh() {

import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import javafx.scene.layout.StackPane;

import java.util.List;

public class GameTableView extends StackPane {
  public GameTableView() {}

  public void show (PlayerData playerData) {}

  public void displayActionOptions(GamePhase gamePhase) {}

  public void displayDevCardOptions(List<DevelopmentType> devCards) {}

  public void displayDiceRoll(Color playerColor, int rolledNum) {
  }

  public void refresh(GamePlayer activePlayer) {
  }

  public void displayBoard(GameBoard gameBoard) {
  }

  public void showError(String errorMessage) {
  }
}
