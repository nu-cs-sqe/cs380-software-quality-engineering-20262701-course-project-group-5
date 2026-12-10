package catan.game_table.ui.views;

import catan.game_table.domain.Color;

import java.util.List;

public class LobbyView {
    public void show () {}

    public String choosePlayerCount() {
        return "";
    }

    public void showError(String errorMessage) {
    }

    public String chooseName(Color color) {
        return "";
    }

    public List<Color> getColorList(int playerCount) {
        return List.of();
    }

    public void onStart(Runnable capture) {
    }
}
