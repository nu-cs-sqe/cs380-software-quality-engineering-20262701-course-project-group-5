package catan.game_table.domain.development;


import catan.game_table.domain.Color;
import catan.game_table.domain.ScoreTracker;
import catan.game_table.domain.bank.BankResourceDistributor;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.match_model.TurnState;
import catan.game_table.domain.piece.*;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.*;
import org.easymock.EasyMock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DevelopmentHelperTests {

    @ParameterizedTest
    @CsvSource({
        "ACTION, 1, true",
        "ROLL, 1, true",
        "PRODUCTION, 1, false",
        "ACTION, 0, false",
        "ACTION, 2, false"
    })
    public void DevelopmentHelper_canPlayCards_tests(String state, int amount, boolean expectedResult) {
        HashMap<Color, GamePlayer> playerMap = EasyMock.createMock(HashMap.class);
        DevelopmentHelper developmentHelper = new DevelopmentHelper(playerMap);

        TurnState turnState = TurnState.valueOf(state);

        boolean actualResult = developmentHelper.canPlayCards(Color.BLUE, turnState, amount);
        assertEquals(expectedResult, actualResult);

    }

    @ParameterizedTest
    @CsvSource({"MONOPOLY", "VICTORY_POINT", "YEAR_OF_PLENTY"})
    public void DevelopmentHelper_removeCards_tests(String card_type) {
        GamePlayer bluePlayer = EasyMock.createMock(GamePlayer.class);
        HashMap<Color, GamePlayer> playerMap = new HashMap<>();

        Color playerColor = Color.BLUE;

        playerMap.put(playerColor, bluePlayer);
        DevelopmentHelper developmentHelper = new DevelopmentHelper(playerMap);
        DevelopmentType card = DevelopmentType.valueOf(card_type);

        try {
            bluePlayer.removeDevelopment(card);
            EasyMock.expectLastCall();

            EasyMock.replay(bluePlayer);

            developmentHelper.removeCardFromInventory(playerColor, card);

        } catch (Exception e) {
            throw new RuntimeException("This is a checked exception,  it shouldn't happen during the test");
        }

        EasyMock.verify(bluePlayer);
    }

}
