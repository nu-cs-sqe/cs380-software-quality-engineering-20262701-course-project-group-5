package catan.game_table.domain.models;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import javafx.util.Pair;

public class LobbyModel {
  private static final String BUNDLE_BASE_NAME = "messages";

  private static final Locale ENGLISH = Locale.ENGLISH;
  private static final Locale SPANISH = Locale.forLanguageTag("es");

  private Locale selectedLocale = ENGLISH;

  public LobbyModel() {}

  public void toggleLanguage() {
    if (selectedLocale.equals(ENGLISH)) {
      selectedLocale = SPANISH;
    } else {
      selectedLocale = ENGLISH;
    }
  }

  public void capturePlayerDataFromInputs(List<Pair<String, String>> rawInput) {}

  public ResourceBundle getResourceBundle() {
    return ResourceBundle.getBundle(BUNDLE_BASE_NAME, SPANISH);
  }
}
