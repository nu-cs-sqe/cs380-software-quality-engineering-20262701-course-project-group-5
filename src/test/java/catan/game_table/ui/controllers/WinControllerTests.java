package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePhase;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.views.WinView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class WinControllerTests {

    @Test
    public void canHandleEventType_test_win_check_event() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        WinView winView = EasyMock.createMock(WinView.class);
        WinController controller = new WinController(gameSession, winView);

        Event winCheck = new WinCheckEvent();


        assertTrue(controller.canHandleEventType(winCheck));
    }

    @Test
    public void canHandleEventType_test_free_play_event() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        WinView winView = EasyMock.createMock(WinView.class);
        WinController controller = new WinController(gameSession, winView);

        Event freePlayEvent = new FreePlayEvent(Color.BLUE);


        assertFalse(controller.canHandleEventType(freePlayEvent));
    }

    @Test
    public void startHandlingEvent_red_9_active_free_play_queued() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        WinView winView = EasyMock.createMock(WinView.class);
        WinController controller = new WinController(gameSession, winView);

        GamePlayer redPlayer = EasyMock.createMock(GamePlayer.class);

        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(new WinCheckEvent());
        gameSession.beginCurrentEvent(EasyMock.isA(WinController.class));
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(Color.RED);
        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        EasyMock.expect(gameSession.getPlayerWithColor(Color.RED)).andReturn(redPlayer);

        // called by finalize event
        gameSession.completeCurrentEvent(controller);
        EasyMock.expectLastCall();

        EasyMock.expect(redPlayer.getAmountOfVictoryPointCards()).andReturn(0);
        EasyMock.expect(redPlayer.getVictoryPoints()).andReturn(9);

        EasyMock.replay(gameSession, redPlayer, winView);

        WinController controller = new WinController(gameSession, winView);
        controller.update();

        EasyMock.verify(gameSession, redPlayer, winView);
    }

    @Test
    public void startHandlingEvent_red_9_with_one_vp_wins() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        WinView winView = EasyMock.createMock(WinView.class);

        GamePlayer redPlayer = EasyMock.createMock(GamePlayer.class);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(Color.RED);
        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        EasyMock.expect(gameSession.getPlayerWithColor(Color.RED)).andReturn(redPlayer);

        gameSession.stopGame();
        EasyMock.expectLastCall();

        EasyMock.expect(redPlayer.getAmountOfVictoryPointCards()).andReturn(1);
        EasyMock.expect(redPlayer.getVictoryPoints()).andReturn(9);
        EasyMock.expect(redPlayer.getPlayerData()).andReturn(new PlayerData(Color.RED, "RED"));

        winView.showWinner(Color.RED, "RED", 1, 10);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, redPlayer, winView);

        WinController controller = new WinController(gameSession, winView);
        controller.startHandlingEvent();

        EasyMock.verify(gameSession, redPlayer, winView);
    }

    @Test
    public void startHandlingEvent_red_11_score_wins() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        WinView winView = EasyMock.createMock(WinView.class);

        GamePlayer redPlayer = EasyMock.createMock(GamePlayer.class);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(Color.RED);
        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        EasyMock.expect(gameSession.getPlayerWithColor(Color.RED)).andReturn(redPlayer);

        gameSession.stopGame();
        EasyMock.expectLastCall();

        EasyMock.expect(redPlayer.getAmountOfVictoryPointCards()).andReturn(0);
        EasyMock.expect(redPlayer.getVictoryPoints()).andReturn(11);
        EasyMock.expect(redPlayer.getPlayerData()).andReturn(new PlayerData(Color.RED, "RED"));

        winView.showWinner(Color.RED, "RED", 0, 11);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, redPlayer, winView);

        WinController controller = new WinController(gameSession, winView);
        controller.startHandlingEvent();

        EasyMock.verify(gameSession, redPlayer, winView);
    }


    @Test
    public void startHandlingEvent_duringGameSetup() {
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        WinView winView = EasyMock.createMock(WinView.class);
        WinController controller = new WinController(gameSession, winView);

        GamePlayer redPlayer = EasyMock.createMock(GamePlayer.class);

        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(new WinCheckEvent());
        gameSession.beginCurrentEvent(EasyMock.isA(WinController.class));
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(Color.RED);
        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.SETUP);
        EasyMock.expect(gameSession.getPlayerWithColor(Color.RED)).andReturn(redPlayer);

        // called by finalize event
        gameSession.completeCurrentEvent(controller);
        EasyMock.expectLastCall();

        // I suppose these dont matter
        // but still need them so that the function doesnt crash
        // will put the VPs at 20 just to show it doesnt check during setup
        EasyMock.expect(redPlayer.getAmountOfVictoryPointCards()).andReturn(0);
        EasyMock.expect(redPlayer.getVictoryPoints()).andReturn(20);

        EasyMock.replay(gameSession, redPlayer, winView);

        WinController controller = new WinController(gameSession, winView);
        controller.update();

        EasyMock.verify(gameSession, redPlayer, winView);
    }

}
