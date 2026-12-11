package catan.game_table.ui.views;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePhase;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.ResourceStack;
import javafx.util.Pair;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.function.Consumer;

public class GameTableView {
  private ResourceBundle messages;
  private static final Locale ENGLISH = Locale.forLanguageTag("en");
  private static final String BUNDLE_NAME = "messages";
  private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
  private Consumer<String> onActionChoice;
  private Consumer<Pair<String, List<DevelopmentType>>> onDevCardChoice;

  public GameTableView() {
    messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
  }

  public void show(PlayerData playerData) {
    final String playerTurnMessage = messages.getString("playerTurnMessage");
    Color playerColor = playerData.color();
    String playerName = playerData.name();
    System.out.println(playerColor.toString() + " Player " + playerName + playerTurnMessage);
  }

  public void setOnActionChoice(Consumer<String> onActionChoice) {
    this.onActionChoice = onActionChoice;
  }
  public void setOnDevCardChoice(Consumer<Pair<String, List<DevelopmentType>>> onDevCardChoice) {
    this.onDevCardChoice = onDevCardChoice;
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
    onActionChoice.accept(userInput);
  }

  public void displayDiceRoll(Color color, int rolledNum) {
    System.out.println(color.toString() + " Player rolled " + rolledNum);
  }

  public void displayDevCardOptions(List<DevelopmentType> devCards) {
    for(int i = 0; i < devCards.size(); i++) {
      System.out.println((i + 1) + ". " + devCards.get(i).toString() + " Card");
    }
    String userInput = scanner.nextLine();
    onDevCardChoice.accept(new Pair<>(userInput, devCards));
  }

  public void refresh(GamePlayer activePlayer) {
    PlayerInventory playerInventory = activePlayer.getInventory();
    List<ResourceStack> resources = playerInventory.getResources();
    List<DevelopmentType> devCards = playerInventory.getDevelopments();
    System.out.println("Inventory:");
    for(int i = 0; i < resources.size(); i++) {
      System.out.print("Resources: ");
      String resourceType = resources.get(i).toString();
      int size = resources.get(i).getSize();
      System.out.print(size + " " + resourceType + ", ");
      if(i == resources.size() - 1) {
        System.out.println(resourceType + ": " + size);
      }
    }
    for(int j = 0; j < devCards.size(); j++) {
      System.out.print("Development Cards: ");
      String devCardType = devCards.get(j).toString();
      System.out.print(devCardType + ", ");
      if(j == devCards.size() - 1) {
        System.out.println(devCardType);
      }
    }
  }

  public void displayBoard(GameBoard gameBoard) {
    BoardTranslation boardTranslation = new BoardTranslation(gameBoard);
    boardTranslation.printBoard();
  }

  public void showError(String errorMessage) {
    System.out.println(errorMessage);
  }
}
