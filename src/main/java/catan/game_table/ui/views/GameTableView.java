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
  public String displayActionOptions(GamePhase gamePhase) {
    if(gamePhase == GamePhase.SETUP) {
      final String setupActionOptions = messages.getString("setupActionOptions");
      System.out.println(setupActionOptions);
    }
    else {
      final String regularActionOptions = messages.getString("regularActionOptions");
      System.out.println(regularActionOptions);
    }
    return scanner.nextLine();
  }

  public void displayDiceRoll(Color color, int rolledNum) {
    System.out.println("Player rolled" + rolledNum);
  }

  public void refresh() {

  }
}
