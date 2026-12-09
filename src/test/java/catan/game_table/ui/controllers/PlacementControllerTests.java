package catan.game_table.ui.controllers;

import catan.game_table.domain.GameSession;
import catan.game_table.domain.award.LongestRoadHelper;
import catan.game_table.domain.board.LocationMap;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.ui.views.PlacementView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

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

}