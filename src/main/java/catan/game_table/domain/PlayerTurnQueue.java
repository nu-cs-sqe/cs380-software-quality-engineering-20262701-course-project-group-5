package catan.game_table.domain;

import java.util.List;

public class PlayerTurnQueue {

  private final List<Color> players;
  private int currentPlayerIndex;

  public PlayerTurnQueue(List<Color> players) {
    this.players = List.copyOf(players);
    this.currentPlayerIndex = 0;
  }

  public Color getCurrentPlayer() {
    return this.players.get(this.currentPlayerIndex);
  }

  public void advanceToNextPlayer() {
    this.currentPlayerIndex++;
    this.currentPlayerIndex %= this.players.size();
  }

}
