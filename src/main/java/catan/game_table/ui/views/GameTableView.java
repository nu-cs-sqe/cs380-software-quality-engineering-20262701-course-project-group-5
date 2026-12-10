package catan.game_table.ui.views;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePhase;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import javafx.scene.layout.StackPane;

import java.util.List;

public class GameTableView extends StackPane {
  public GameTableView() {}

  public void show (PlayerData playerData) {}

  public void displayActionOptions(GamePhase gamePhase) {}

  public void displayDevCardOptions(List<DevelopmentType> devCards) {}

  public void displayDiceRoll(Color playerColor, int rolledNum) {
  }

  public void refresh(GamePlayer activePlayer) {
  }

  public void displayBoard(GameBoard gameBoard) {
  }

  public void showError(String errorMessage) {
  }
}
