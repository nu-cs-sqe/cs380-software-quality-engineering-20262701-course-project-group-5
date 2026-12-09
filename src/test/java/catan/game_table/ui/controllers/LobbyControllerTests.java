package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.StartGameEvent;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.views.LobbyView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LobbyControllerTests {

    @Test
    public void start_LobbyViewIsShown() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.show();
        EasyMock.expectLastCall();

        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        lobbyController.start();

        EasyMock.verify(lobbyView);
    }
}
