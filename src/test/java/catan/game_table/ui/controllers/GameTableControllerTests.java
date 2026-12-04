package catan.game_table.ui.controllers;

import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.match_model.GameSession;
import catan.game_table.ui.views.GameTableView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

public class GameTableControllerTests {
    @Test
    public void updateWithoutEvent_ViewIsRefreshed() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);

        gameTableView.refresh();
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.updateWithoutEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }
}
