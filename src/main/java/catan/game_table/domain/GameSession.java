package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.player.GamePlayer;

import java.util.List;

public class GameSession implements GamePlayersHolder {
    public Event peekCurrentEvent() {
        return null;
    }

    public void insertFollowupEvents(List<Event> events) {
    }

    public void completeCurrentEvent() {
    }

    public GamePlayer getPlayerWithColor(Color playerColor) {
        return null;
    }
}
