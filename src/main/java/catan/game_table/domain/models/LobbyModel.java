package catan.game_table.domain.models;

import javafx.util.Pair;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class LobbyModel {
  private static final String BUNDLE_BASE_NAME = "message";

  private static final Locale ENGLISH = Locale.ENGLISH;
  private static final Locale SPANISH = Locale.forLanguageTag("es");

  public LobbyModel() {}

  public void capturePlayerDataFromInputs(List<Pair<String, String>> rawInput) {}

  public ResourceBundle getResourceBundle() {
    return ResourceBundle.getBundle(BUNDLE_BASE_NAME, SPANISH);
  }
}
