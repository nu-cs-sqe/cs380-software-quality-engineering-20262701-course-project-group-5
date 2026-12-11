package catan.game_table.ui.controllers;

import catan.game_table.domain.GameController;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.ui.views.WinView;

public class WinController extends GameController {



    public WinController(GameSession gameSession, WinView winView) {
        super(gameSession);
    }

    @Override
    protected boolean canHandleEventType(Event event) {
        return event instanceof WinCheckEvent;
    }

    @Override
    protected void startHandlingEvent() {

    }
}
