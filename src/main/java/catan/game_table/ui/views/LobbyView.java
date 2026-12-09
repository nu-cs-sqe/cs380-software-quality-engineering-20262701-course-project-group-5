package catan.game_table.ui.views;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

import javafx.util.Pair;

public class LobbyView {
  private ResourceBundle messages;
  private static final Locale ENGLISH = Locale.forLanguageTag("en");
  private static final Locale SPANISH = Locale.forLanguageTag("es");
  private static final String BUNDLE_NAME = "messages";

  public LobbyView() {
    messages = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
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

  public int choosePlayerCount() {
    Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    final String playerNumPrompt = messages.getString("playerNumPrompt");
    final String invalidNum = messages.getString("invalidNum");
    System.out.println(playerNumPrompt);

    while (true) {
      String userInput = scanner.nextLine();
      switch (userInput) {
        case "3":
          final String languageSetEnglish = messages.getString("select3Players");
          System.out.println(languageSetEnglish);
          return 3;
        case "4":
          final String languageSetSpanish = messages.getString("select4Players");
          System.out.println(languageSetSpanish);
          return 4;
        default:
          System.out.println(invalidNum);
      }
    }
  }

  public void showError(String errorMessage) {}

  public List<Pair<String, String>> getRawPlayerDataInputs() {
    return List.of();
  }

  public void updateDisplay(ResourceBundle resourceBundle) {
  }
}
