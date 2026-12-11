package catan.game_table.ui.controllers;

import catan.game_table.domain.*;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.FreePlayEvent;
import catan.game_table.domain.events.WinCheckEvent;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.ui.views.WinView;

import java.util.List;
import java.util.Optional;

public class WinController extends GameController {

    private final WinView view;

    public WinController(GameSession gameSession, WinView winView) {
        super(gameSession);
        this.view = winView;
    }

    @Override
    protected boolean canHandleEventType(Event event) {
        return event instanceof WinCheckEvent;
    }

    @Override
    protected void startHandlingEvent() {
        Color currentPlayerColor = this.gameSession.getCurrentPlayerColor();
        GamePlayer player = this.gameSession.getPlayerWithColor(currentPlayerColor);

        int victoryPointCards = player.getAmountOfVictoryPointCards();
        int victoryPointTally = player.getVictoryPoints() + victoryPointCards;

        if (this.gameSession.getGamePhase() != GamePhase.SETUP && victoryPointTally >= Constants.VICTORY_POINT_THRESHOLD) {
            this.handledEvent = Optional.empty();
            this.gameSession.stopGame();

            this.view.showWinner(currentPlayerColor, player.getPlayerData().name(), victoryPointCards, victoryPointTally);

            return;
        }

        // player might not be done, so queue up a turn for them
        this.gameSession.insertFollowupEvents(List.of(new FreePlayEvent(currentPlayerColor)));

        // finish handling the current event
        this.finishHandlingEvent();


    }
}
