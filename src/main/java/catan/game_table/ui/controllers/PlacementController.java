package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.GameController;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.Location;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.PieceData;
import catan.game_table.domain.piece.PieceType;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.ui.util.LocationMap;
import catan.game_table.ui.views.PlacementView;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

public class PlacementController extends GameController {

    private static final int SETTLEMENT_POINTS = 1;
    private static final int CITY_UPGRADE_POINTS = 1;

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

        placementView.setPlaceCallback(this::onPlace);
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

        enforceHandledEventIsPlacementEvent();

        Event currentEvent = handledEvent.get();

        if (currentEvent instanceof PlacementEvent placementEvent) {
            handlePlacementEvent(placementEvent);
        } else {
            throw new IllegalStateException("Unexpected value: " + currentEvent);
        }

    }

    private void handlePlacementEvent(PlacementEvent event) {

        Piece pieceToPlace = event.getPiece();
        PieceData pieceData = pieceToPlace.getPieceData();
        PieceType pieceType = pieceData.getPieceType();
        Set<Location> validSpots = placementHelper.getAndCacheValidSpots(pieceToPlace);
        Set<String> validSpotIDs = validSpots.stream().map(locationMap::getIDFromLocation).collect(Collectors.toSet());

        placementView.show();
        placementView.showValidSpots(pieceType.name(), validSpotIDs);

    }

    void onPlace(String locationID) {

        enforceHandledEventIsPlacementEvent();

        PlacementEvent event = (PlacementEvent) handledEvent.get();

        Piece pieceToPlace = event.getPiece();
        Location locationToPlace = locationMap.getLocationFromID(locationID);

        if (!tryPlace(pieceToPlace, locationToPlace)) {
            placementView.showInvalidPlacementMessage();
            return;
        }

        handlePlacementAfterEffect(event);

        placementView.hide();

        finishHandlingEvent();

    }

    private void enforceHandledEventIsPlacementEvent() {
        try {
            if (!(handledEvent.orElseThrow() instanceof PlacementEvent)) {
                throw new IllegalStateException("Handled event is not a " + PlacementEvent.class.getSimpleName());
            }
        } catch (NoSuchElementException e) {
            throw new IllegalStateException("Handled event is empty");
        }
    }

    private boolean tryPlace(Piece pieceToPlace, Location locationToPlace) {
        try {
            placementHelper.place(pieceToPlace, locationToPlace);
        } catch (InvalidPlacementException e) {
            return false;
        }
        return true;
    }

    private void handlePlacementAfterEffect(PlacementEvent event) {
        Piece placedPiece = event.getPiece();
        PieceData pieceData = placedPiece.getPieceData();
        PieceType pieceType = pieceData.getPieceType();
        Color playerColor = event.getPlayerColor();
        switch (pieceType) {
            case ROAD -> {
                longestRoadHelper.updateLongestRoad();
                if (longestRoadHelper.longestRoadChanged()) {
                    insertWinCheckEvent();
                    placementView.showLongestRoadMessage(playerColor);
                }
            }
            case SETTLEMENT -> {
                addVictoryPointsToPlayerWithColor(playerColor, SETTLEMENT_POINTS);
                insertWinCheckEvent();
            }
            case CITY -> {
                addVictoryPointsToPlayerWithColor(playerColor, CITY_UPGRADE_POINTS);
                insertWinCheckEvent();
            }
            default -> {
            }
        }
    }

    private void insertWinCheckEvent() {
        WinCheckEvent winCheckEvent = new WinCheckEvent();
        gameSession.insertFollowupEvents(List.of(winCheckEvent));
    }

    private void addVictoryPointsToPlayerWithColor(Color playerColor, int points) {
        GamePlayer player = gameSession.getPlayerWithColor(playerColor);
        player.addVictoryPoints(points);
    }

}
