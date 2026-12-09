package catan.game_table.ui.controllers;

import catan.game_table.domain.GameController;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.LocationMap;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.PlacementEvent;
import catan.game_table.ui.views.PlacementView;

public class PlacementController extends GameController {

    public PlacementController(
            GameSession gameSession,
            PlacementView placementView,
            PlacementHelper placementHelper,
            LocationMap locationMap,
            LongestRoadHelper longestRoadHelper
    ) {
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
        throw new IllegalStateException();
    }

}
