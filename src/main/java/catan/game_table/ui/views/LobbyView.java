package catan.game_table.ui.views;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;

import javafx.util.Pair;

public class LobbyView {
  private ResourceBundle messages;
  private static final String BUNDLE_BASE_NAME = "messages";
  private static final Locale ENGLISH = Locale.ENGLISH;
  private static final Locale SPANISH = Locale.forLanguageTag("es");

  public LobbyView() {
    messages = ResourceBundle.getBundle(BUNDLE_BASE_NAME, ENGLISH);
  }

  private void chooseLanguage() {
    Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
    final String languageOptions = messages.getString("languageOptions");
    final String languagePrompt = messages.getString("languageOptions");
    final String invalidChoice = messages.getString("invalidChoice");
    System.out.println(languageOptions);
    System.out.println(languagePrompt);

    while (true) {
      String userInput = scanner.nextLine();
      switch (userInput) {
        case "1":
          messages = ResourceBundle.getBundle(BUNDLE_BASE_NAME, ENGLISH);
          final String languageSetEnglish = messages.getString("setLanguage");
          System.out.println(languageSetEnglish);
          return;
        case "2":
          messages = ResourceBundle.getBundle(BUNDLE_BASE_NAME, SPANISH);
          final String languageSetSpanish = messages.getString("setLanguage");
          System.out.println(languageSetSpanish);
          return;
        default:
          System.out.println(invalidChoice);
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
