package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.ui.views.LobbyView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LobbyControllerTests {

    @Test
    public void updateWithoutEvent_LobbyViewIsShown() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);

        lobbyView.show();
        EasyMock.expectLastCall();

        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView);

        lobbyController.updateWithoutEvent();

        EasyMock.verify(lobbyView);
    }

    // canHandleEventType(Event event) tests
    @Test
    public void canHandleEventType_StartGameEvent_True() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        StartGameEvent event = new StartGameEvent();

        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView);

        assertTrue(lobbyController.canHandleEventType(event));

        EasyMock.verify(lobbyView);
    }

    @Test
    public void canHandleEventType_FreePlayEvent_False() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        FreePlayEvent event = new FreePlayEvent(Color.BLUE);

        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView);

        assertFalse(lobbyController.canHandleEventType(event));

        EasyMock.verify(lobbyView);
    }

    // startHandlingEvent()
    @Test
    public void startHandlingEvent_ShowLobby() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);

        lobbyView.show();
        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView);

        lobbyController.startHandlingEvent();

        EasyMock.verify(lobbyView);
    }
}
