package catan.game_table.domain;

import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.domain.player.GamePlayer;
import catan.mvc_util.Observer;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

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

    gameSession.startGame();
    assertDoesNotThrow(gameSession::advanceToNextPlayer);

    EasyMock.verify(queue);
  }

  @Test
  public void advanceToNextPlayer_GameSessionJustEnded_And_Throw_Exception() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);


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


    gameSession.startGame();
    assertDoesNotThrow(gameSession::stopGame);
  }

  @Test
  public void stopGame_called_twice_throws() {
    PlayerTurnQueue queue = EasyMock.createMock(PlayerTurnQueue.class);
    Map<Color, GamePlayer> players = EasyMock.createMock(Map.class);
    GameSession gameSession = new GameSession(players, queue);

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

}
