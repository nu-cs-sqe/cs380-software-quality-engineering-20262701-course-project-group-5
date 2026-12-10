package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.player.GamePlayer;

import java.util.List;
import java.util.Map;

public class GameSession implements GamePlayersHolder {

    private final Map<Color, GamePlayer> players;

    public GameSession(Map<Color, GamePlayer> sessionPlayers, PlayerTurnQueue turnQueue) {
        this.players = sessionPlayers;
    }

    public Event peekCurrentEvent() {
        return null;
    }

    public void insertFollowupEvents(List<Event> events) {
    }

    public void completeCurrentEvent() {
    }

    @Override
    public GamePlayer getPlayerWithColor(Color playerColor) {
        if (!this.players.containsKey(playerColor)) {
            throw new IllegalArgumentException();
        }
        return this.players.get(playerColor);
    }

    @Override
    public Map<Color, GamePlayer> getPlayers() {
        return null;
    }
}
