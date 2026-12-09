package catan.game_table.ui.controllers;

import catan.game_table.domain.GameController;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.Location;
import catan.game_table.domain.board.LocationMap;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.piece.Piece;
import catan.game_table.ui.views.PlacementView;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PlacementController extends GameController {

    private final PlacementView placementView;
    private final PlacementHelper placementHelper;
    private final LocationMap locationMap;
    private final LongestRoadHelper longestRoadHelper;

    public PlacementController(
            GameSession gameSession,
            PlacementView placementView,
            PlacementHelper placementHelper,
            LocationMap locationMap,
            LongestRoadHelper longestRoadHelper
    ) {
        super(gameSession);
        this.placementView = placementView;
        this.placementHelper = placementHelper;
        this.locationMap = locationMap;
        this.longestRoadHelper = longestRoadHelper;
    }

    @Override
    protected void updateWithoutEvent() {

    }

    @Override
    protected boolean canHandleEventType(Event event) {
        return event instanceof PlacementEvent;
    }

    @Override
    protected void startHandlingEvent() {

        if (!isEventBeingHandled()) {
            throw new IllegalStateException();
        }

        Event currentEvent = handledEvent.get();

        if (currentEvent instanceof PlacementEvent placementEvent) {
            handlePlacementEvent(placementEvent);
        } else {
            throw new IllegalStateException("Unexpected value: " + currentEvent);
        }

    }

    private void handlePlacementEvent(PlacementEvent event) {

        Piece pieceToPlace = event.getPiece();
        Set<Location> validSpots = placementHelper.getAndCacheValidSpots(pieceToPlace);
        Set<String> validSpotIDs = validSpots.stream().map(locationMap::getIDFromLocation).collect(Collectors.toSet());

        placementView.show();
        placementView.showValidSpots(validSpotIDs);

    }

    void onPlace(String locationID) {

        if (!isEventBeingHandled()) {
            throw new IllegalStateException();
        }

        if (!(handledEvent.get() instanceof PlacementEvent event)) {
            throw new IllegalStateException();
        }

        Piece pieceToPlace = event.getPiece();
        Location locationToPlace = locationMap.getLocationFromID(locationID);

        try {
            placementHelper.place(pieceToPlace, locationToPlace);
        } catch (InvalidPlacementException e) {
            // TODO
        }

        longestRoadHelper.updateLongestRoad();

        WinCheckEvent winCheckEvent = new WinCheckEvent();
        gameSession.insertFollowupEvents(List.of(winCheckEvent));

        placementView.hide();

        finishHandlingEvent();

    }
}
