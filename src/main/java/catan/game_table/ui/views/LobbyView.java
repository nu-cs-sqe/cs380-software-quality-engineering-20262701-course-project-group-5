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
  private static final Locale SPANISH = Locale.forLanguageTag("es");
  private static final String BUNDLE_NAME = "messages";
  private final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
  private Runnable onPlayerStart;

  public LobbyView() {
    messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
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
    System.out.println(namePrompt + playerColor.toString() + playerWord);
    return scanner.nextLine();
  }
}
