package ui;

import java.util.Locale;
import java.util.ResourceBundle;

import catan.game_table.ui.views.LobbyView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
  private static final int containerWidth = 800;
  private static final int containerHeight = 600;
  private static final String BUNDLE_NAME = "messages";
  private static final Locale ENGLISH = Locale.ENGLISH;

  @Override
  public void start(Stage stage) {
    LobbyView startView = new LobbyView();
    ResourceBundle resourceBundle = ResourceBundle.getBundle(BUNDLE_NAME, ENGLISH);
    startView.updateDisplay(resourceBundle);
    Scene scene = new Scene(startView, containerWidth, containerHeight);
    stage.setScene(scene);
    stage.setFullScreen(true);
    stage.show();
  }

  public static void main(String[] args) {
    launch();
  }
}