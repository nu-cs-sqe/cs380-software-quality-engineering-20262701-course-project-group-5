package catan.game_table.ui.controllers;

import catan.game_table.ui.views.LobbyView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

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
}
