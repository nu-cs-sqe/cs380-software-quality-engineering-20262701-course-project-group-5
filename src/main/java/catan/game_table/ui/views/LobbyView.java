package catan.game_table.ui.views;

import java.util.List;
import java.util.ResourceBundle;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Pair;

public class LobbyView extends StackPane {
  private Text titleCredit;
  private Text titleCatan;
  private Text tagLine;

  private Button startGameButton;
  private Button englishButton;
  private Button spanishButton;

  private static final int containerWidth = 500;
  private static final int buttonBoxWidth = 300;
  private static final int containerSpacing = 350;
  private static final int titleBoxSpacing = -5;
  private static final int buttonBoxSpacing = 30;

  public void showError(String errorMessage) {}

  public List<Pair<String, String>> getRawPlayerDataInputs() {
    return List.of();
  }

    public LobbyView() {
      this.getStyleClass().add("root-pane");

      VBox container = new VBox(containerSpacing);
      container.setAlignment(Pos.CENTER);
      container.setMaxWidth(containerWidth);

      VBox titleBox = createTitle();
      VBox buttonBox = createButtons();

      container.getChildren().addAll(
              titleBox, buttonBox
      );
      this.getChildren().add(container);

      this.getStylesheets().add(
              getClass().getResource("/styles/startpage-style.css").toExternalForm()
      );
    }

    private VBox createTitle() {
      VBox titleBox = new VBox(titleBoxSpacing);
      titleBox.setAlignment(Pos.TOP_CENTER);

      titleCredit = new Text();
      titleCredit.getStyleClass().add("title-credit");

      titleCatan = new Text();
      titleCatan.getStyleClass().add("title-catan");

      tagLine = new Text();
      tagLine.getStyleClass().add("title-credit");

      titleBox.getChildren().addAll(titleCredit, titleCatan, tagLine);

      return titleBox;
    }

    private VBox createButtons() {
      VBox buttonBox = new VBox(buttonBoxSpacing);
      buttonBox.setAlignment(Pos.BOTTOM_CENTER);
      buttonBox.setMaxWidth(buttonBoxWidth);

      startGameButton = new Button();
      startGameButton.getStyleClass().add("btn");
      startGameButton.setMaxWidth(Double.MAX_VALUE);

      englishButton = new Button();
      englishButton.getStyleClass().add("btn");
      englishButton.setMaxWidth(Double.MAX_VALUE);

      spanishButton = new Button();
      spanishButton.getStyleClass().add("btn");
      spanishButton.setMaxWidth(Double.MAX_VALUE);

      buttonBox.getChildren().addAll(
              startGameButton, englishButton, spanishButton
      );
      return buttonBox;
    }

    public void updateDisplay(ResourceBundle bundle) {
      this.titleCredit.setText(bundle.getString("startView.title.Credit"));
      this.titleCatan.setText(bundle.getString("startView.title.Catan"));
      this.tagLine.setText(bundle.getString("startView.tagLine"));
      this.startGameButton.setText(bundle.getString("startView.startGameButton"));
      this.englishButton.setText(bundle.getString("startView.englishButton"));
      this.spanishButton.setText(bundle.getString("startView.englishButton"));

    }
}


