package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.ui.controllers.MockController;
import catan.game_table.ui.controllers.MockEvent;
import catan.mvc_util.Observer;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class GameSessionTests {

  @Test
  public void GetPlayerWithColor_Success() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);

    GamePlayer redPlayer = EasyMock.createMock(GamePlayer.class);
    Color red = Color.RED;

    Map<Color, GamePlayer> players = new HashMap<>();

    players.put(red, redPlayer);

    GameSession gameSession = new GameSession(players, queue);

    GamePlayer received = gameSession.getPlayerWithColor(red);

    assertEquals(redPlayer, received);
  }


  @Test
  public void GetPlayerWithColor_NonExistingPlayer_ThrowException() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);

    GamePlayer redPlayer = EasyMock.createMock(GamePlayer.class);
    Color red = Color.RED;

    Map<Color, GamePlayer> players = new HashMap<>();

    players.put(red, redPlayer);

    GameSession gameSession = new GameSession(players, queue);

    assertThrows(IllegalArgumentException.class, () -> gameSession.getPlayerWithColor(Color.WHITE));
  }

  @Test
  public void getCurrentPlayerColor_GameSessionJustInitialized() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    EasyMock.expect(queue.getCurrentPlayer()).andReturn(Color.BLUE);
    EasyMock.replay(queue);

    Color res = assertDoesNotThrow(gameSession::getCurrentPlayerColor);
    assertEquals(Color.BLUE, res);

    EasyMock.verify(queue);
  }

  @Test
  public void getCurrentPlayerColor_GameSessionJustStarted() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    EasyMock.expect(queue.getCurrentPlayer()).andReturn(Color.BLUE);
    EasyMock.replay(queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    Color res = assertDoesNotThrow(gameSession::getCurrentPlayerColor);
    assertEquals(Color.BLUE, res);

    EasyMock.verify(queue);
  }

  @Test
  public void getCurrentPlayerColor_GameSessionJustEnded_And_Throw_Exception() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    gameSession.stopGame();
    assertThrows(IllegalStateException.class, gameSession::getCurrentPlayerColor);
  }

  @Test
  public void advanceToNextPlayer_GameSessionJustInitialized_And_Throw_exception() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    assertThrows(IllegalStateException.class, gameSession::advanceToNextPlayer);
  }

  @Test
  public void advanceToNextPlayer_GameSessionJustStarted() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    queue.advanceToNextPlayer();
    EasyMock.expectLastCall();
    EasyMock.replay(queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    assertDoesNotThrow(gameSession::advanceToNextPlayer);

    EasyMock.verify(queue);
  }

  @Test
  public void advanceToNextPlayer_GameSessionJustEnded_And_Throw_Exception() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    gameSession.stopGame();
    assertThrows(IllegalStateException.class, gameSession::advanceToNextPlayer);
  }

  @Test
  public void stopGame_called_before_startGame_fails() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    assertThrows(IllegalStateException.class, gameSession::stopGame);
  }

  @Test
  public void stopGame_called_after_game_start_succeeds() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    assertDoesNotThrow(gameSession::stopGame);
  }

  @Test
  public void stopGame_called_twice_throws() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    gameSession.stopGame();
    assertThrows(IllegalStateException.class, gameSession::stopGame);
  }

  @Test
  public void peekCurrentEvent_before_game_start() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    Event expected = new StartGameEvent();
    Event actual = gameSession.peekCurrentEvent();

    // I dont feel like making an actual .equals method for these
    // if I do it directly it compares pointers so it returns this:
    // Expected :catan.game_table.domain.events.StartGameEvent@16736040
    // Actual   :catan.game_table.domain.events.StartGameEvent@7c5d1d25
    assertEquals(expected.getClass(), actual.getClass());
  }

  @Test
  public void peekCurrentEvent_throws_error_after_game_end() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    addMockEventHandlerToGameSession(gameSession);
    gameSession.startGame();
    gameSession.stopGame();

    assertThrows(IllegalStateException.class, gameSession::peekCurrentEvent);
  }

  @Test
  public void addEventHandler_one_call() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    Observer handler = EasyMock.createMock(Observer.class);

    GameSession gameSession = new GameSession(players, queue);

    assertDoesNotThrow(() -> gameSession.addEventHandler(handler));
  }

  @Test
  public void addEventHandler_two_calls() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    Observer handler = EasyMock.createMock(Observer.class);

    GameSession gameSession = new GameSession(players, queue);

    assertDoesNotThrow(() -> gameSession.addEventHandler(handler));
    assertDoesNotThrow(() -> gameSession.addEventHandler(handler));
  }

  @Test
  public void removeEventHandler_one_call() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    Observer handler = EasyMock.createMock(Observer.class);

    GameSession gameSession = new GameSession(players, queue);

    assertDoesNotThrow(() -> gameSession.removeEventHandler(handler));
  }

  @Test
  public void removeEventHandler_two_calls() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    Observer handler = EasyMock.createMock(Observer.class);

    GameSession gameSession = new GameSession(players, queue);

    assertDoesNotThrow(() -> gameSession.removeEventHandler(handler));
    assertDoesNotThrow(() -> gameSession.removeEventHandler(handler));
  }


  @Test
  public void queueEventForLater_before_start() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    Event freePlayEvent = new FreePlayEvent(Color.BLUE);

    gameSession.queueLaterEvent(freePlayEvent);

    Event expected = new StartGameEvent();
    Event actual = gameSession.peekCurrentEvent();

    assertEquals(expected.getClass(), actual.getClass());
    assertNotEquals(expected.getClass(), freePlayEvent.getClass());
  }

  @Test
  public void insertFollowUpEventTests_no_dependencies() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    gameSession.insertFollowupEvents(List.of(new MockEvent()));
    gameSession.insertFollowupEvents(List.of(new WinCheckEvent()));

    List<Event> actualEvents = gameSession.getEvents();
    List<Event> expectedEvents = List.of(new WinCheckEvent(), new MockEvent());

    int len = expectedEvents.size();
    int len2 = actualEvents.size();

    assertEquals(len, len2);
    for (int i = 0; i < len; i++) {
      assertEquals(expectedEvents.get(i).getClass(), actualEvents.get(i).getClass());
    }
  }


  @Test
  public void beginCurrentEvent_before_game_starts() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    assertThrows(IllegalStateException.class, () -> gameSession.beginCurrentEvent(new MockController(gameSession)));
  }


  @Test
  public void beginCurrentEvent_after_game_ends() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    GameController controller = addMockEventHandlerToGameSession(gameSession);

    gameSession.startGame();
    gameSession.stopGame();
    assertThrows(IllegalStateException.class, () -> gameSession.beginCurrentEvent(controller));
  }

  @Test
  public void beginCurrentEvent_never_ending_free_play() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    addMockEventHandlerToGameSession(gameSession);

    gameSession.startGame();
    // TODO: implemnt, accidentally commited with other fix
  }

  @Test
  public void startGame_no_more_elements_afterwards() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    Observer handler = new GameController(gameSession) {
      @Override
      protected boolean canHandleEventType(Event event) {
        return true;
      }

      @Override
      protected void startHandlingEvent() {
        this.gameSession.beginCurrentEvent(this);
      }
    };

    gameSession.addEventHandler(handler);
    gameSession.addObserver(handler);

    assertThrows(NoSuchElementException.class, gameSession::startGame);

  }


  @Test
  public void startGameTwice() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    addMockEventHandlerToGameSession(gameSession);

    gameSession.startGame();
    assertThrows(IllegalStateException.class, gameSession::startGame);
  }

  @Test
  public void startGameAfterStop() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    addMockEventHandlerToGameSession(gameSession);

    gameSession.startGame();
    gameSession.stopGame();
    assertThrows(IllegalStateException.class, gameSession::startGame);
  }

  @Test
  public void startGame_one_free_play_but_no_handlers() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    gameSession.queueLaterEvent(new FreePlayEvent(Color.RED));

    Observer handler = new GameController(gameSession) {
      @Override
      protected boolean canHandleEventType(Event event) {
        return event instanceof StartGameEvent;
      }

      @Override
      protected void startHandlingEvent() {
        this.gameSession.beginCurrentEvent(this);
      }
    };

    gameSession.addEventHandler(handler);
    gameSession.addObserver(handler);

    assertThrows(NoSuchElementException.class, gameSession::startGame);

  }

  @Test
  public void startGame_no_one_handles_two_free_play_events() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    gameSession.queueLaterEvent(new FreePlayEvent(Color.RED));
    gameSession.queueLaterEvent(new FreePlayEvent(Color.BLUE));

    Observer handler = new GameController(gameSession) {
      @Override
      protected boolean canHandleEventType(Event event) {
        return event instanceof StartGameEvent;
      }

      @Override
      protected void startHandlingEvent() {
        this.gameSession.beginCurrentEvent(this);
      }
    };

    gameSession.addEventHandler(handler);
    gameSession.addObserver(handler);

    assertThrows(NoSuchElementException.class, gameSession::startGame);
  }

  @Test
  public void startGame_success() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    gameSession.queueLaterEvent(new FreePlayEvent(Color.RED));

    addMockEventHandlerToGameSession(gameSession);

    assertDoesNotThrow(gameSession::startGame);
  }

  @Test
  public void completeCurrentEvent_before_game_Start() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    assertThrows(IllegalStateException.class, () -> gameSession.completeCurrentEvent(new MockController(gameSession)));
  }

  @Test
  public void completeCurrentEvent_after_game_ends() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    GameController controller = addMockEventHandlerToGameSession(gameSession);

    gameSession.startGame();
    gameSession.stopGame();
    assertThrows(IllegalStateException.class, () -> gameSession.completeCurrentEvent(controller));
  }


  @Test
  public void completeCurrentEvent_with_different_observer() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);
    addMockEventHandlerToGameSession(gameSession);

    Observer other = EasyMock.createMock(Observer.class);

    gameSession.startGame();
    assertThrows(IllegalArgumentException.class, () -> gameSession.completeCurrentEvent(other));
  }

  @Test
  public void completeCurrentEvent_success() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

    gameSession.queueLaterEvent(new FreePlayEvent(Color.RED));
    gameSession.queueLaterEvent(new FreePlayEvent(Color.BLUE));

    GameController handler = new GameController(gameSession) {
      @Override
      protected boolean canHandleEventType(Event event) {
        return true;
      }

      @Override
      protected void startHandlingEvent() {
        // explicityly do nothing
      }
    };

    gameSession.addEventHandler(handler);
    gameSession.addObserver(handler);
    addMockEventHandlerToGameSession(gameSession);

    gameSession.startGame();
    assertDoesNotThrow(() -> gameSession.beginCurrentEvent(handler));
    assertDoesNotThrow(() -> gameSession.completeCurrentEvent(handler));

  }



  // for some reason startGame depends on every other function while also
  // every function depending on this one
  // so do this so I dont have to
  private static MockController addMockEventHandlerToGameSession(GameSession gameSession) {
    MockController controller = new MockController(gameSession);
    gameSession.addEventHandler(controller);
    gameSession.insertFollowupEvents(List.of(new MockEvent(), new MockEvent()));
    return controller;
  }

}
