package catan.game_table.domain;

import catan.game_table.domain.events.Event;

import java.util.List;

public class GameSession {
    public Event peekCurrentEvent() {
        return null;
    }

    public void insertFollowupEvents(List<Event> events) {
    }

    public void completeCurrentEvent() {
    }
}
