package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.WinCheckEvent;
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

}
