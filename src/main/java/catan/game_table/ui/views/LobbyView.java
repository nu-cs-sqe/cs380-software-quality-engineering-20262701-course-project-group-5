package catan.game_table.ui.views;

import java.util.List;
import java.util.ResourceBundle;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Pair;

public class LobbyView extends StackPane {
  private Text titleCredit;
  private Text titleCatan;

  private Button startGameButton;
  private Button languageButton;

  private static final int containerWidth = 500;
  private static final int buttonBoxWidth = 300;
  private static final int containerSpacing = 50;
  private static final int titleBoxSpacing = -5;
  private static final int buttonBoxSpacing = 30;

  public LobbyView() {
    this.getStyleClass().add("root-pane");

    VBox container = new VBox(containerSpacing);
    container.setAlignment(Pos.CENTER);
    container.setMaxWidth(containerWidth);

    VBox titleBox = createTitle();
    VBox playerDataInputs = createTextBoxes();
    VBox buttonBox = createButtons();

    container.getChildren().addAll(
            titleBox, playerDataInputs, buttonBox
    );
    this.getChildren().add(container);

    this.getStylesheets().add(
            getClass().getResource("/styles/setupstyle.css").toExternalForm()
    );
  }

    private VBox createTitle() {
      VBox titleBox = new VBox(titleBoxSpacing);
      titleBox.setAlignment(Pos.TOP_CENTER);

      titleCredit = new Text();
      titleCredit.getStyleClass().add("title-credit");

      titleCatan = new Text();
      titleCatan.getStyleClass().add("title-catan");

      titleBox.getChildren().addAll(titleCredit, titleCatan);

      return titleBox;
    }

    private VBox createTextBoxes() {
      VBox inputContainer = new VBox();
      inputContainer.setAlignment(Pos.CENTER);

      Label labelOne = new Label("Player 1");
      TextField playerOne = new TextField();

      Label labelTwo = new Label("Player 2");
      TextField playerTwo = new TextField();

      Label labelThree = new Label("Player 3");
      TextField playerThree = new TextField();

      Label labelFour = new Label("Player 4");
      TextField playerFour = new TextField();

      inputContainer.getChildren().addAll(labelOne, playerOne, labelTwo, playerTwo, labelThree, playerThree, labelFour, playerFour);
      return inputContainer;
    }

    private VBox createButtons() {
      VBox buttonBox = new VBox(buttonBoxSpacing);
      buttonBox.setAlignment(Pos.BOTTOM_CENTER);
      buttonBox.setMaxWidth(buttonBoxWidth);

      startGameButton = new Button();
      startGameButton.getStyleClass().add("btn");
      startGameButton.setMaxWidth(Double.MAX_VALUE);

      languageButton = new Button();
      languageButton.getStyleClass().add("btn");
      languageButton.setMaxWidth(Double.MAX_VALUE);

      buttonBox.getChildren().addAll(
              startGameButton, languageButton
      );
      return buttonBox;
    }

  public void updateDisplay(ResourceBundle bundle) {
    this.titleCredit.setText(bundle.getString("startView.title.Credit"));
    this.titleCatan.setText(bundle.getString("startView.title.Catan"));
    this.startGameButton.setText(bundle.getString("startView.startGameButton"));
    this.languageButton.setText(bundle.getString("startView.languageButton"));
  }

  public void setOnLanguageAction(Runnable handler) {
    this.languageButton.setOnAction(e -> handler.run());
  }

  public void showError(String errorMessage) {}

  public List<Pair<String, String>> getRawPlayerDataInputs() {
    return List.of();
  }
}


