package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.domain.player.GamePlayer;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class GameSession implements GamePlayersHolder, CurrentPlayerHolder {

    private final Map<Color, GamePlayer> players;
    private final PlayerTurnQueue playerTurnQueue;
    private final Deque<Event> eventQueue;

    private boolean gameStarted;
    private GamePhase gamePhase;

    public GameSession(Map<Color, GamePlayer> sessionPlayers, PlayerTurnQueue turnQueue) {
        this.players = sessionPlayers;
        this.playerTurnQueue = turnQueue;
        this.gameStarted = false;
        this.gamePhase = GamePhase.SETUP;
        this.eventQueue = new LinkedList<>();
        this.eventQueue.addFirst(new StartGameEvent());
    }

    public void startGame() {
        this.gamePhase = GamePhase.REGULAR;
        this.gameStarted = true;
    }

    public void stopGame() {
        this.crashIfGameOver();
        this.crashIfBeforeGameStart();
        this.gamePhase = GamePhase.GAME_OVER;
    }

    // I do not want to keep retyping this every time
    // so make it a function
    private void crashIfGameOver() {
        if (this.gamePhase == GamePhase.GAME_OVER) {
            throw new IllegalStateException("Game is over");
        }
    }

    private void crashIfBeforeGameStart() {
        if (!this.gameStarted) {
            throw new IllegalStateException("Game has not started");
        }
    }

    public Event peekCurrentEvent() {
        this.crashIfGameOver();
        return this.eventQueue.getFirst();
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
    public Color getCurrentPlayerColor() {
        this.crashIfGameOver();
        return this.playerTurnQueue.getCurrentPlayer();
    }

    public void advanceToNextPlayer() {
        this.crashIfGameOver();
        this.crashIfBeforeGameStart();
        this.playerTurnQueue.advanceToNextPlayer();
    }

    @Override
    public Map<Color, GamePlayer> getPlayers() {
        return null;
    }
}
