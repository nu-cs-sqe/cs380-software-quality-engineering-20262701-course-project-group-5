package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.player.GamePlayer;
import catan.mvc_util.Observer;

import java.util.List;
import java.util.Map;

public class GameSession implements GamePlayersHolder {
    public GameSession(Map<Color, GamePlayer> playerMap, PlayerTurnQueue playerTurnQueue) {
    }

    public Event peekCurrentEvent() {
        return null;
    }

    public void stopGame() {}

    public void insertFollowupEvents(List<Event> events) {
    }

    public Color getCurrentPlayerColor() {
        return Color.NONE;
    }

    public void completeCurrentEvent() {
    }

    public void queueLaterEvent(Event event) {
    }

    public GamePhase getGamePhase() {
        return GamePhase.SETUP;
    }

    @Override
    public GamePlayer getPlayerWithColor(Color playerColor) {
        return null;
    }

    @Override
    public Map<Color, GamePlayer> getPlayers() {
        return null;
    }

    public void beginCurrentEvent(Observer handler) {
    }
}
