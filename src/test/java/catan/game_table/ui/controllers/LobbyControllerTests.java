package catan.game_table.ui.controllers;

import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.ui.views.LobbyView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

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
}
