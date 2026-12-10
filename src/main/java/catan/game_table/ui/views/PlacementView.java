package catan.game_table.ui.views;

import catan.game_table.domain.Color;

import java.util.Set;
import java.util.function.Consumer;

public class PlacementView implements View {
    @Override
    public void show() {

    }

    @Override
    public void hide() {

    }

    public void showValidSpots(String pieceTypeName, Set<String> validSpotIDs) {

    }

    public void setPlaceCallback(Consumer<String> callback) {
    }

    public void showInvalidPlacementMessage() {

    }

    public void showLongestRoadMessage(Color playerColor) {
    }

}
