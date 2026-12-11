package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.domain.player.GamePlayer;
import catan.mvc_util.Observed;
import catan.mvc_util.Observer;

import java.util.*;

public class GameSession extends Observed implements GamePlayersHolder, CurrentPlayerHolder {

    private final Map<Color, GamePlayer> players;
    private final PlayerTurnQueue playerTurnQueue;
    private final Deque<Event> eventQueue;
    private final Set<Observer> viableHandlers;

    private boolean gameStarted;
    private GamePhase gamePhase;

    public GameSession(Map<Color, GamePlayer> sessionPlayers, PlayerTurnQueue turnQueue) {
        this.players = sessionPlayers;
        this.playerTurnQueue = turnQueue;
        this.gameStarted = false;
        this.gamePhase = GamePhase.SETUP;
        this.viableHandlers = new HashSet<>();

        // we dont have any concurrency
        // and a liked list would have O(1) removal and stuff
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

    public void addEventHandler(Observer handler) {
        // it is implemented as a set so I don't need to check for duplicates
        this.viableHandlers.add(handler);
    }

    public void removeEventHandler(Observer handler) {
        this.removeObserver(handler);
    }

    public Event peekCurrentEvent() {
        this.crashIfGameOver();
        return this.eventQueue.getFirst();
    }

    public void queueLaterEvent(Event event) {
        this.crashIfGameOver();
        this.eventQueue.addLast(event);
    }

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
