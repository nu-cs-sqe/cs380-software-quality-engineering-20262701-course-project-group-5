package catan.game_table.ui.views;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePhase;

public class GameTableView {
  public GameTableView() {}

  public void displayActionOptions(GamePhase gamePhase) {
    if(gamePhase == GamePhase.SETUP) {
      System.out.println("[B]uild");
      System.out.println("[V]iew Board");
    }
    else {
      System.out.println("[B]uild");
      System.out.println("[P]lay Development Card");
      System.out.println("[R]oll Dice");
      System.out.println("[T]rade");
      System.out.println("[V]iew Board");
    }
  }

  public void displayDiceRoll(Color color, int rolledNum) {
    System.out.println("Player rolled" + rolledNum);
  }

  public void refresh() {

  }

  public void displayWinner(Color color) {
    System.out.println(color.getClass() + "Player wins");
  }
}
