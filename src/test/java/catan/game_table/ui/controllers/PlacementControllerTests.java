package catan.game_table.ui.controllers;

import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.LocationMap;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.domain.events.ProductionEvent;
import catan.game_table.ui.views.PlacementView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlacementControllerTests {

    @Test
    public void UpdateWithoutEvent_ExpectNothingHappens() {

        GameSession gameSession = EasyMock.createMock(GameSession.class);
        PlacementView placementView = EasyMock.createMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );
        placementController.updateWithoutEvent();

        EasyMock.verify(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

    }

    @Test
    public void CanHandleEventType_GivenValidEvent_ExpectTrue() {

        GameSession gameSession = EasyMock.createMock(GameSession.class);
        PlacementView placementView = EasyMock.createMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        Event placementEvent = EasyMock.createMock(PlacementEvent.class);
        EasyMock.replay(placementEvent);

        boolean result = placementController.canHandleEventType(placementEvent);

        assertTrue(result);

    }

    @Test
    public void CanHandleEventType_GivenInvalidEvent_ExpectFalse() {

        GameSession gameSession = EasyMock.createMock(GameSession.class);
        PlacementView placementView = EasyMock.createMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        ProductionEvent productionEvent = EasyMock.createMock(ProductionEvent.class);
        EasyMock.replay(productionEvent);

        boolean result = placementController.canHandleEventType(productionEvent);

        assertFalse(result);

    }

    @Test
    public void StartHandlingEvent_GivenEmptyHandledEvent_ExpectIllegalStateException() {

        GameSession gameSession = EasyMock.createMock(GameSession.class);
        PlacementView placementView = EasyMock.createMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        Event productionEvent = EasyMock.createMock(ProductionEvent.class);
        EasyMock.replay(productionEvent);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(productionEvent);

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        assertThrows(IllegalStateException.class, placementController::startHandlingEvent);

    }

}