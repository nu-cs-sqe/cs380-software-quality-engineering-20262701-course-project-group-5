package catan.game_table.ui.views;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.util.function.IntConsumer;

import javafx.util.Pair;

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
    System.out.println("Settlers of Catan");
    System.out.println("Hit Enter to Start:");
    String userInput = scanner.nextLine();
    if (userInput.isEmpty() && onPlayerStart != null) {
      onPlayerStart.run();
    }
  }

  public void setOnStart(Runnable onPlayerStart) {
    this.onPlayerStart = onPlayerStart;
  }

  public ResourceBundle chooseLanguage() {
    Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    final String languageOptions = messages.getString("languageOptions");
    final String languagePrompt = messages.getString("languagePrompt");
    final String invalidChoice = messages.getString("invalidChoice");
    System.out.println(languageOptions);
    System.out.println(languagePrompt);

    while (true) {
      String userInput = scanner.nextLine();
      switch (userInput) {
        case "1":
          messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
          final String languageSetEnglish = messages.getString("setLanguage");
          System.out.println(languageSetEnglish);
          return messages;
        case "2":
          messages = ResourceBundle.getBundle(BUNDLE_NAME, SPANISH);
          final String languageSetSpanish = messages.getString("setLanguage");
          System.out.println(languageSetSpanish);
          return messages;
        default:
          System.out.println(invalidChoice);
      }
    }
  }

  public void choosePlayerCount(IntConsumer onChosen) {
    Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    final String playerNumPrompt = messages.getString("playerNumPrompt");
    System.out.println(playerNumPrompt);
    int playerNum = Integer.parseInt(scanner.nextLine());
    onChosen.accept(playerNum);
  }

  public void showError(String errorMessage) {
    System.out.println(errorMessage);
  }

  public List<Pair<String, String>> getRawPlayerDataInputs() {
    return List.of();
  }

  public void updateDisplay(ResourceBundle resourceBundle) {
  }
}
