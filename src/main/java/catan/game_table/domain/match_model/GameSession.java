package catan.game_table.domain.match_model;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePhase;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;

import java.util.List;

public class GameSession {
  public GameSession() {
  }

  public Color getCurrentPlayerColor() {
    return Color.NONE;
  }

  public void queueLaterEvent(Event event) {
  }

  public void completeCurrentEvent() {
  }

    public GamePlayer getPlayerWithColor(Color currentPlayerColor) {
      return new GamePlayer(new PlayerData(Color.NONE, "Player"), new PlayerInventory(List.of(), List.of(), List.of()));
    }

    public Event peekCurrentEvent() {
      return new WinCheckEvent();
    }

    public GamePhase getGamePhase() {
      return GamePhase.SETUP;
    }
}
