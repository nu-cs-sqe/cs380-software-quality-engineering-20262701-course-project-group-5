package catan.game_table.domain.events;

import catan.game_table.domain.Color;
import catan.game_table.domain.resource.ResourceStack;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class InitiateTradeEvent extends Event {
    public InitiateTradeEvent(Color playerColor, Optional<Set<List<ResourceStack>>> offerAndRequest) {

    }
}
