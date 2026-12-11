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

    @Test
    public void advanceCurrentPlayer_one_item_in_list_called_once() {
        Color expectedColor = Color.RED;
        PlayerTurnQueue playerTurnQueue = new PlayerTurnQueue(List.of(expectedColor));

        playerTurnQueue.advanceToNextPlayer();
        Color actualColor = playerTurnQueue.getCurrentPlayer();

        assertEquals(expectedColor, actualColor);
    }

    @Test
    public void advanceCurrentPlayer_two_items_in_list_called_once() {
        Color expectedColor = Color.WHITE;
        PlayerTurnQueue playerTurnQueue = new PlayerTurnQueue(List.of(Color.RED, expectedColor));

        playerTurnQueue.advanceToNextPlayer();
        Color actualColor = playerTurnQueue.getCurrentPlayer();

        assertEquals(expectedColor, actualColor);
    }

    @Test
    public void advanceCurrentPlayer_two_items_in_list_called_twice() {
        Color expectedColor = Color.RED;
        PlayerTurnQueue playerTurnQueue = new PlayerTurnQueue(List.of(expectedColor, Color.WHITE));

        playerTurnQueue.advanceToNextPlayer();
        playerTurnQueue.advanceToNextPlayer();
        Color actualColor = playerTurnQueue.getCurrentPlayer();

        assertEquals(expectedColor, actualColor);
    }
}
