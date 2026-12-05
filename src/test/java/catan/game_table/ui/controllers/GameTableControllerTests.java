package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.events.DiceRollEvent;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.domain.match_model.GameSession;
import catan.game_table.domain.piece.City;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.Road;
import catan.game_table.ui.views.GameTableView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    // canHandleEventType(Event event) tests
    @Test
    public void canHandleEventType_FreePlayEventForBluePlayer_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        FreePlayEvent event = new FreePlayEvent(Color.BLUE);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_PlacementEventOfOrangeRoad_False() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        PlacementEvent event = new PlacementEvent(new Road(), Color.ORANGE);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertFalse(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_DiceRollEvent_RolledFive_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        int tokenRolled = 5;
        DiceRollEvent event = new DiceRollEvent(tokenRolled);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }
}
