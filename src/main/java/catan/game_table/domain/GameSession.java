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
    private final Set<Observer> currentEventHandlers;
    private final Set<Observer> pendingCompletions;

    private boolean gameStarted;
    private GamePhase gamePhase;

    public GameSession(Map<Color, GamePlayer> sessionPlayers, PlayerTurnQueue turnQueue) {
        this.players = sessionPlayers;
        this.playerTurnQueue = turnQueue;
        this.gameStarted = false;
        this.gamePhase = GamePhase.SETUP;
        this.viableHandlers = new HashSet<>();
        this.currentEventHandlers = new HashSet<>();
        this.pendingCompletions = new HashSet<>();

        // we dont have any concurrency
        // and a liked list would have O(1) removal and stuff
        this.eventQueue = new LinkedList<>();
        this.eventQueue.addFirst(new StartGameEvent());

    }

    public void startGame() {

        if (this.gameStarted) {
            throw new IllegalStateException();
        }

        this.crashIfGameOver();
        this.gamePhase = GamePhase.REGULAR;
        this.gameStarted = true;

        // from docs:
        // Starts the game by advancing the event queue and calling notifyObservers until
        // beginCurrentEvent is called to indicate an event is being handled.


        while (this.currentEventHandlers.isEmpty()) {
            this.notifyObservers();
            this.eventQueue.removeFirst();
        }
        // which means we check the `currentEventHandlers` for stuff
        this.eventQueue.pollFirst(); // get rid of StartGameEvent

        // if no follow-up events are queued, something went wrong
        // or no handlers are being put in, something also went wrong
        if (this.eventQueue.isEmpty() || this.currentEventHandlers.isEmpty()) {
            throw new NoSuchElementException();
        }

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
        this.crashIfGameOver();

        // docs:
        // Inserts all the Events in events directly after the current event in the queue,
        // in the order that they appear indexed in the list. If events is empty, nothing happens.

        // since a deque only lets you insert at the front and at the back
        // this function will first pop, the head
        // walk backwards through the list of eventsadding them at the front
        // and then add the current event at the front again

        Event currentEvent = this.eventQueue.pollFirst();

        // cant use addAll because that adds at the end of the list
        for (Event event : events.reversed()) {
            this.eventQueue.addFirst(event);
        }

        if (currentEvent != null) {
            this.eventQueue.addFirst(currentEvent);
        }

    }

    // for testing purposes
    public List<Event> getEvents() {
        return List.copyOf(this.eventQueue.stream().toList());
    }


    public void beginCurrentEvent(Observer handler) {
        this.crashIfGameOver();
        this.crashIfBeforeGameStart();

        if (!viableHandlers.contains(handler)) {
            throw new IllegalArgumentException("not registered as a handler");
        }

        if (this.currentEventHandlers.contains(handler)) {
            throw new IllegalStateException("Already handling current event");
        }

        this.currentEventHandlers.add(handler);
    }

    // overload that exists just so I dont have to deal with syntax errors in unrelated tests
    public void completeCurrentEvent(Observer handler) {
        this.crashIfBeforeGameStart();
        this.crashIfGameOver();

        if (!this.currentEventHandlers.contains(handler) || !this.viableHandlers.contains(handler)) {
            throw new IllegalArgumentException();
        }

        this.currentEventHandlers.remove(handler);
        this.viableHandlers.remove(handler);

        // If there are subsequently no remaining handlers for this event,
        // the event queue advances and observers are notified via notifyObservers
        // until beginCurrentEvent is called on a later event.
        if (this.currentEventHandlers.isEmpty()) {
            this.eventQueue.removeFirst();

            if (this.eventQueue.isEmpty()) {
                throw new NoSuchElementException("Event queue is empty somehow");
            }

            this.viableHandlers.clear();

            this.notifyObservers();
        }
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
        return Map.copyOf(this.players);
    }

    public GamePhase getGamePhase() {
        return this.gamePhase;
    }

    public void setGamePhase(GamePhase gamePhase) {
        this.gamePhase = gamePhase;
    }

}
