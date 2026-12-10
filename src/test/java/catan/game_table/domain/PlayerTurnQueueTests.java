package catan.game_table.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTurnQueueTests {

    @Test
    public void getCurrentPlayer_one_item_in_list() {
        Color expectedColor = Color.RED;
        PlayerTurnQueue playerTurnQueue = new PlayerTurnQueue(List.of(expectedColor));

        Color actualColor = playerTurnQueue.getCurrentPlayer();

        assertEquals(expectedColor, actualColor);
    }

    @Test
    public void getCurrentPlayer_two_items_in_list() {
        Color expectedColor = Color.RED;
        PlayerTurnQueue playerTurnQueue = new PlayerTurnQueue(List.of(expectedColor, Color.WHITE));

        Color actualColor = playerTurnQueue.getCurrentPlayer();

        assertEquals(expectedColor, actualColor);
    }
}
