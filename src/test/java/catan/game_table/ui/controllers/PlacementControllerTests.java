package catan.game_table.ui.controllers;

import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.Location;
import catan.game_table.domain.board.LocationMap;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.board.Vertex;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.domain.events.ProductionEvent;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.Settlement;
import catan.game_table.ui.views.PlacementView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.Set;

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

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        assertThrows(IllegalStateException.class, placementController::startHandlingEvent);

    }

    @Test
    public void StartHandlingEvent_GivenPlacementEvent_ExpectProperCallSequence() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        PlacementView placementView = EasyMock.createMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        Event placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(Settlement.class);
        EasyMock.expect(((PlacementEvent) placementEvent).getPiece()).andReturn(pieceToPlace);
        EasyMock.replay(placementEvent);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location vertexA = EasyMock.createMock(Vertex.class);
        Location vertexB = EasyMock.createMock(Vertex.class);
        Set<Location> validSpots = Set.of(vertexA, vertexB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(vertexA)).andReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(vertexB)).andReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        placementController.update();

        EasyMock.verify(placementEvent, placementHelper, locationMap, placementView);

    }

}