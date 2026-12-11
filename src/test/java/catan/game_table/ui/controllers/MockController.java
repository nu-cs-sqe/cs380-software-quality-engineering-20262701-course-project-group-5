package catan.game_table.ui.controllers;

import catan.game_table.domain.GameController;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.events.StartGameEvent;


import java.util.List;

public class MockController extends GameController  {
    public MockController(GameSession gameSession) {
        super(gameSession);
        this.gameSession.addObserver(this);
    }

    @Override
    protected boolean canHandleEventType(Event event) {
        return event instanceof StartGameEvent || event instanceof MockEvent;
    }

    @Override
    protected void startHandlingEvent() {
        this.handledEvent = java.util.Optional.ofNullable(this.gameSession.peekCurrentEvent());
        this.gameSession.insertFollowupEvents(List.of(new MockEvent(), new MockEvent(), new MockEvent(), new MockEvent()));
        this.gameSession.beginCurrentEvent(this);

    }
}
