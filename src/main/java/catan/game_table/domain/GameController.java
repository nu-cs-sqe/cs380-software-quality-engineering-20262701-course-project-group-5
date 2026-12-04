package catan.game_table.domain;

import catan.game_table.domain.match_model.GameSession;

public abstract class GameController {
    protected final GameSession gameSession;

    protected GameController(GameSession gameSession) {
        this.gameSession = gameSession;
    }

    protected void updateWithoutEvent() {

    }

}
