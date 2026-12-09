package catan.game_table.ui.views;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

import catan.game_table.domain.Color;

public class LobbyView {
  private ResourceBundle messages;
  private static final Locale ENGLISH = Locale.forLanguageTag("en");
  private static final String BUNDLE_NAME = "messages";
  private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
  private Runnable onPlayerStart;
  private final List<Color> colorList;

  public LobbyView() {
    messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
    this.colorList = List.of(Color.BLUE, Color.ORANGE, Color.RED, Color.WHITE);
  }

  public void show() {
    final String catanTitle = messages.getString("catanTitle");
    final String startPrompt = messages.getString("startPrompt");
    System.out.println(catanTitle);
    System.out.println(startPrompt);
    String userInput = scanner.nextLine();
    if (userInput.isEmpty() && onPlayerStart != null) {
      onPlayerStart.run();
    }
  }

  public void setOnStart(Runnable onPlayerStart) {
    this.onPlayerStart = onPlayerStart;
  }

  public String choosePlayerCount() {
    final String playerNumPrompt = messages.getString("playerNumPrompt");
    System.out.println(playerNumPrompt);
    return scanner.nextLine();
  }

  public void showError(String errorMessage) {
    System.out.println(errorMessage);
  }

  public String chooseName(Color playerColor) {
    final String namePrompt = messages.getString("namePrompt");
    final String playerWord = messages.getString("playerWord");
    final String playerColorText = playerColor.toString();
    System.out.println(namePrompt + " " + playerColorText.toLowerCase() +  " " + playerWord);
    return scanner.nextLine();
  }

  public List<Color> getColorList(int playerCount) {
    return colorList.subList(0, playerCount);
  }
}
