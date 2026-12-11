package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.*;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.domain.events.ProductionEvent;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.ui.util.LocationMap;
import catan.game_table.ui.views.PlacementView;
import org.easymock.EasyMock;
import org.easymock.IMockBuilder;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

public class PlacementControllerTests {

    @Test
    public void Constructor_ExpectCallbacksWired() {

        GameSession gameSession = EasyMock.createMock(GameSession.class);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        List<Object> actualArgs = new ArrayList<>();
        placementView.setPlaceCallback(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            actualArgs.addAll(Arrays.asList(EasyMock.getCurrentArguments()));
            return null;
        });

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        IMockBuilder<PlacementController> builder = EasyMock.partialMockBuilder(PlacementController.class);
        builder.withConstructor(
                GameSession.class, PlacementView.class, PlacementHelper.class, LocationMap.class, LongestRoadHelper.class
        );
        builder.withArgs(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        builder.addMockedMethod("onPlace");
        PlacementController placementController = builder.createMock();

        placementController.onPlace("");
        EasyMock.expectLastCall();
        EasyMock.replay(placementController);

        ((Consumer<String>) actualArgs.getFirst()).accept("");

        EasyMock.verify(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        EasyMock.verify(placementController);

    }

    @Test
    public void UpdateWithoutEvent_ExpectNothingHappens() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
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
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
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
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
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
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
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
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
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

    @Test
    public void OnPlace_GivenEmptyHandledEvent_ExpectIllegalStateException() {

        GameSession gameSession = EasyMock.createMock(GameSession.class);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        assertThrows(IllegalStateException.class, () -> placementController.onPlace(""));

    }

    @Test
    public void OnPlace_GivenPlacementEventWithRoad_AndValidID_AndSameLongestRoad_ExpectPiecePlaced_AndCurrentEventFinished() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.checkOrder(gameSession, true);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        PlacementEvent placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(Road.class);
        EasyMock.expect(placementEvent.getPiece()).andStubReturn(pieceToPlace);
        Color playerColor = Color.RED;
        EasyMock.expect(placementEvent.getPlayerColor()).andStubReturn(playerColor);

        PieceData pieceData = EasyMock.createMock(PieceData.class);
        EasyMock.expect(pieceToPlace.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(PieceType.ROAD);

        EasyMock.replay(placementEvent, pieceToPlace, pieceData);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location edgeA = EasyMock.createMock(Edge.class);
        Location edgeB = EasyMock.createMock(Edge.class);
        Set<Location> validSpots = Set.of(edgeA, edgeB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andStubReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(edgeA)).andStubReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(edgeB)).andStubReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        EasyMock.expect(locationMap.getLocationFromID(idA)).andReturn(edgeA);

        try {
            placementHelper.place(pieceToPlace, edgeA);
        } catch (InvalidPlacementException e) {
            throw new RuntimeException(e);
        }
        EasyMock.expectLastCall();

        longestRoadHelper.updateLongestRoad();
        EasyMock.expectLastCall();

        EasyMock.expect(longestRoadHelper.longestRoadChanged()).andReturn(false);

        placementView.hide();
        EasyMock.expectLastCall();

        EasyMock.replay(placementView);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );
        gameSession.completeCurrentEvent(placementController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, placementHelper, locationMap, longestRoadHelper);



        placementController.update();
        placementController.onPlace(idA);

        EasyMock.verify(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        assertFalse(placementController.isEventBeingHandled());

    }

    @Test
    public void OnPlace_GivenPlacementEventWithRoad_AndValidID_AndNewLongestRoad_ExpectPiecePlaced_AndAwardLogic_AndCurrentEventFinished() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.checkOrder(gameSession, true);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        PlacementEvent placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(Road.class);
        EasyMock.expect(placementEvent.getPiece()).andStubReturn(pieceToPlace);
        Color playerColor = Color.RED;
        EasyMock.expect(placementEvent.getPlayerColor()).andStubReturn(playerColor);

        PieceData pieceData = EasyMock.createMock(PieceData.class);
        EasyMock.expect(pieceToPlace.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(PieceType.ROAD);

        EasyMock.replay(placementEvent, pieceToPlace, pieceData);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location edgeA = EasyMock.createMock(Edge.class);
        Location edgeB = EasyMock.createMock(Edge.class);
        Set<Location> validSpots = Set.of(edgeA, edgeB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andStubReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(edgeA)).andStubReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(edgeB)).andStubReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        EasyMock.expect(locationMap.getLocationFromID(idA)).andReturn(edgeA);

        try {
            placementHelper.place(pieceToPlace, edgeA);
        } catch (InvalidPlacementException e) {
            throw new RuntimeException(e);
        }
        EasyMock.expectLastCall();

        longestRoadHelper.updateLongestRoad();
        EasyMock.expectLastCall();

        EasyMock.expect(longestRoadHelper.longestRoadChanged()).andReturn(true);

        placementView.showLongestRoadMessage(playerColor);
        EasyMock.expectLastCall();

        List<Event> followupEvents = new ArrayList<>();
        gameSession.insertFollowupEvents(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            followupEvents.addAll((List<Event>) EasyMock.getCurrentArguments()[0]);
            return null;
        });

        placementView.hide();
        EasyMock.expectLastCall();

        EasyMock.replay(placementView);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        gameSession.completeCurrentEvent(placementController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, placementHelper, locationMap, longestRoadHelper);


        placementController.update();
        placementController.onPlace(idA);

        EasyMock.verify(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        assertEquals(1, followupEvents.size());
        assertInstanceOf(WinCheckEvent.class, followupEvents.getFirst());
        assertFalse(placementController.isEventBeingHandled());

    }

    @Test
    public void OnPlace_GivenPlacementEventWithSettlement_AndValidID_ExpectPiecePlaced_AndWinCheckEventInserted_AndCurrentEventFinished() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.checkOrder(gameSession, true);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        PlacementEvent placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(Settlement.class);
        Color playerColor = Color.RED;
        EasyMock.expect(placementEvent.getPiece()).andStubReturn(pieceToPlace);
        EasyMock.expect(placementEvent.getPlayerColor()).andStubReturn(playerColor);

        PieceData pieceData = EasyMock.createMock(PieceData.class);
        EasyMock.expect(pieceToPlace.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(PieceType.SETTLEMENT);

        EasyMock.replay(placementEvent, pieceToPlace, pieceData);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location vertexA = EasyMock.createMock(Vertex.class);
        Location vertexB = EasyMock.createMock(Vertex.class);
        Set<Location> validSpots = Set.of(vertexA, vertexB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andStubReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(vertexA)).andStubReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(vertexB)).andStubReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        EasyMock.expect(locationMap.getLocationFromID(idA)).andReturn(vertexA);

        try {
            placementHelper.place(pieceToPlace, vertexA);
        } catch (InvalidPlacementException e) {
            throw new RuntimeException(e);
        }
        EasyMock.expectLastCall();

        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andStubReturn(player);

        player.addVictoryPoints(1);
        EasyMock.expectLastCall();

        List<Event> followupEvents = new ArrayList<>();
        gameSession.insertFollowupEvents(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            followupEvents.addAll((List<Event>) EasyMock.getCurrentArguments()[0]);
            return null;
        });

        placementView.hide();
        EasyMock.expectLastCall();


        EasyMock.replay(placementView);
        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        gameSession.completeCurrentEvent(placementController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, placementHelper, locationMap, longestRoadHelper, player);


        placementController.update();
        placementController.onPlace(idA);

        EasyMock.verify(gameSession, placementHelper, locationMap, longestRoadHelper, player);
        assertEquals(1, followupEvents.size());
        assertInstanceOf(WinCheckEvent.class, followupEvents.getFirst());
        assertFalse(placementController.isEventBeingHandled());

    }

    @Test
    public void OnPlace_GivenPlacementEventWithCity_AndValidID_ExpectPiecePlaced_AndWinCheckEventInserted_AndCurrentEventFinished() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.checkOrder(gameSession, true);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        PlacementEvent placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(City.class);
        Color playerColor = Color.RED;
        EasyMock.expect(placementEvent.getPiece()).andStubReturn(pieceToPlace);
        EasyMock.expect(placementEvent.getPlayerColor()).andStubReturn(playerColor);

        PieceData pieceData = EasyMock.createMock(PieceData.class);
        EasyMock.expect(pieceToPlace.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(PieceType.CITY);

        EasyMock.replay(placementEvent, pieceToPlace, pieceData);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location vertexA = EasyMock.createMock(Vertex.class);
        Location vertexB = EasyMock.createMock(Vertex.class);
        Set<Location> validSpots = Set.of(vertexA, vertexB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andStubReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(vertexA)).andStubReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(vertexB)).andStubReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        EasyMock.expect(locationMap.getLocationFromID(idA)).andReturn(vertexA);

        try {
            placementHelper.place(pieceToPlace, vertexA);
        } catch (InvalidPlacementException e) {
            throw new RuntimeException(e);
        }
        EasyMock.expectLastCall();

        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andStubReturn(player);

        player.addVictoryPoints(1);
        EasyMock.expectLastCall();

        List<Event> followupEvents = new ArrayList<>();
        gameSession.insertFollowupEvents(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            followupEvents.addAll((List<Event>) EasyMock.getCurrentArguments()[0]);
            return null;
        });

        placementView.hide();
        EasyMock.expectLastCall();

        EasyMock.replay(placementView);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        gameSession.completeCurrentEvent(placementController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, placementHelper, locationMap, longestRoadHelper, player);


        placementController.update();
        placementController.onPlace(idA);

        EasyMock.verify(gameSession, placementHelper, locationMap, longestRoadHelper, player);
        assertEquals(1, followupEvents.size());
        assertInstanceOf(WinCheckEvent.class, followupEvents.getFirst());
        assertFalse(placementController.isEventBeingHandled());

    }

    @Test
    public void OnPlace_GivenPlacementEventWithRobber_AndValidID_ExpectPiecePlaced_AndCurrentEventFinished() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.checkOrder(gameSession, true);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        PlacementEvent placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(Robber.class);
        Color playerColor = Color.RED;
        EasyMock.expect(placementEvent.getPiece()).andStubReturn(pieceToPlace);
        EasyMock.expect(placementEvent.getPlayerColor()).andStubReturn(playerColor);

        PieceData pieceData = EasyMock.createMock(PieceData.class);
        EasyMock.expect(pieceToPlace.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(PieceType.ROBBER);

        EasyMock.replay(placementEvent, pieceToPlace, pieceData);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location hexA = EasyMock.createMock(Hex.class);
        Location hexB = EasyMock.createMock(Hex.class);
        Set<Location> validSpots = Set.of(hexA, hexB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andStubReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(hexA)).andStubReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(hexB)).andStubReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        EasyMock.expect(locationMap.getLocationFromID(idA)).andReturn(hexA);

        try {
            placementHelper.place(pieceToPlace, hexA);
        } catch (InvalidPlacementException e) {
            throw new RuntimeException(e);
        }
        EasyMock.expectLastCall();

        gameSession.insertFollowupEvents(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected method call")).anyTimes();

        placementView.hide();
        EasyMock.expectLastCall();
        EasyMock.replay(placementView);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        gameSession.completeCurrentEvent(placementController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, placementHelper, locationMap, longestRoadHelper);

        placementController.update();
        placementController.onPlace(idA);

        EasyMock.verify(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        assertFalse(placementController.isEventBeingHandled());

    }

    @Test
    public void OnPlace_GivenPlacementEventWithSettlement_AndInvalidID_ExpectInvalidPlacementMessageCall() {

        GameSession gameSession = EasyMock.createNiceMock(GameSession.class);
        EasyMock.checkOrder(gameSession, true);
        PlacementView placementView = EasyMock.createNiceMock(PlacementView.class);
        PlacementHelper placementHelper = EasyMock.createMock(PlacementHelper.class);
        LocationMap locationMap = EasyMock.createMock(LocationMap.class);
        LongestRoadHelper longestRoadHelper = EasyMock.createMock(LongestRoadHelper.class);

        PlacementEvent placementEvent = EasyMock.createMock(PlacementEvent.class);
        Piece pieceToPlace = EasyMock.createMock(Settlement.class);
        Color playerColor = Color.RED;
        EasyMock.expect(placementEvent.getPiece()).andStubReturn(pieceToPlace);
        EasyMock.expect(placementEvent.getPlayerColor()).andStubReturn(playerColor);

        PieceData pieceData = EasyMock.createMock(PieceData.class);
        EasyMock.expect(pieceToPlace.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(PieceType.SETTLEMENT);

        EasyMock.replay(placementEvent, pieceToPlace, pieceData);

        EasyMock.expect(gameSession.peekCurrentEvent()).andStubReturn(placementEvent);

        Location vertexA = EasyMock.createMock(Vertex.class);
        Location vertexB = EasyMock.createMock(Vertex.class);
        Set<Location> validSpots = Set.of(vertexA, vertexB);
        EasyMock.expect(placementHelper.getAndCacheValidSpots(pieceToPlace)).andStubReturn(validSpots);

        String idA = "A";
        String idB = "B";
        EasyMock.expect(locationMap.getIDFromLocation(vertexA)).andStubReturn(idA);
        EasyMock.expect(locationMap.getIDFromLocation(vertexB)).andStubReturn(idB);

        placementView.show();
        EasyMock.expectLastCall();

        Set<String> validSpotIDs = Set.of(idA, idB);
        placementView.showValidSpots(validSpotIDs);
        EasyMock.expectLastCall();

        String idC = "C";
        Location vertexC = EasyMock.createMock(Vertex.class);
        EasyMock.expect(locationMap.getLocationFromID(idC)).andReturn(vertexC);

        try {
            placementHelper.place(pieceToPlace, vertexC);
        } catch (InvalidPlacementException ignored) {
        }

        EasyMock.expectLastCall().andThrow(new InvalidPlacementException("Cannot place settlement at vertex"));

        placementView.showInvalidPlacementMessage();
        EasyMock.expectLastCall();

        gameSession.insertFollowupEvents(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected method call")).anyTimes();

        EasyMock.replay(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);

        PlacementController placementController = new PlacementController(
                gameSession, placementView, placementHelper, locationMap, longestRoadHelper
        );

        placementController.update();
        placementController.onPlace(idC);

        EasyMock.verify(gameSession, placementView, placementHelper, locationMap, longestRoadHelper);
        assertTrue(placementController.isEventBeingHandled());

    }

}