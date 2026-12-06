package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.events.*;
import catan.game_table.domain.match_model.GameSession;
import catan.game_table.domain.piece.Road;
import catan.game_table.ui.views.GameTableView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GameTableControllerTests {
    @Test
    public void updateWithoutEvent_ViewIsShown() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);

        gameTableView.show();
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
    public void canHandleEventType_DiceRollEvent_BluePlayer_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        DiceRollEvent event = new DiceRollEvent(Color.BLUE);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_ProductionEvent_RolledFive_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        int tokenRolled = 5;
        ProductionEvent event = new ProductionEvent(tokenRolled);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_WinEvent_ForBluePlayer_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        WinEvent event = new WinEvent(Color.BLUE);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    // startHandlingEvent()
    @Test
    public void startHandlingEvent_FreePlayEventForBlue_ShowsTableDisplayActionsOptions() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);

        gameTableView.show();
        EasyMock.expectLastCall();
        gameTableView.displayActionOptions();
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        FreePlayEvent freePlayEvent = new FreePlayEvent(Color.BLUE);
        gameTableController.declareHandlingEvent(freePlayEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void startHandlingEvent_DiceRollEventForBlue_ShowTable() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);

        gameTableView.show();
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        DiceRollEvent diceRollEvent = new DiceRollEvent(Color.BLUE);
        gameTableController.declareHandlingEvent(diceRollEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void startHandlingEvent_ProductionEventForRollSix_ShowTable() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);

        gameTableView.show();
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        int rolledNum = 6;
        ProductionEvent productionEvent = new ProductionEvent(rolledNum);
        gameTableController.declareHandlingEvent(productionEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void startHandlingEvent_WinEventForBlue_DisplayBlueWin() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);

        WinEvent winEvent = new WinEvent(Color.BLUE);

        gameTableView.displayWinner(winEvent.getColor());
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.declareHandlingEvent(winEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }
}
