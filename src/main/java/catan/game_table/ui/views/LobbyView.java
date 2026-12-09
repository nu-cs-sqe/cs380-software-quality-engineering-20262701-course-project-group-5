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

  public LobbyView() {
    messages = ResourceBundle.getBundle("messages", ENGLISH);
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
          messages = ResourceBundle.getBundle("messages", ENGLISH);
          final String languageSetEnglish = messages.getString("setLanguage");
          System.out.println(languageSetEnglish);
          return messages;
        case "2":
          messages = ResourceBundle.getBundle("messages", SPANISH);
          final String languageSetSpanish = messages.getString("setLanguage");
          System.out.println(languageSetSpanish);
          return messages;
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
