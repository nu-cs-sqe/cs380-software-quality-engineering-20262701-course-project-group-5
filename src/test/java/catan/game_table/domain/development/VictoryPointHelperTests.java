package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.match_model.TurnState;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.*;
import org.easymock.EasyMock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VictoryPointHelperTests {

  @ParameterizedTest
  @CsvSource({
          "1, ACTION, 9, true", // play 1 VP card with 9 VP already, valid
          "1, ACTION, 8, false", // play 1 VP card with 8 VP only, invalid
          "2, ROLL, 9, true", // play 2 VP, before ROLLING, has 9VP already, valid
          "2, ACTION, 9, true", // play 2 VP, on ACTION, has 9VP already, valid
          "0, ACTION, 9, false" // play 0 VP, with 9VP already, invalid
  })
  public void canPlayVPTests(int amount, String turnStateRaw, int playerScore, boolean expectedResult) {
    TurnState turnState = TurnState.valueOf(turnStateRaw);

    GamePlayer bluePlayer = EasyMock.createMock(GamePlayer.class);
    HashMap<Color, GamePlayer> playerMap = new HashMap<>();
    Color playerColor = Color.BLUE;
    playerMap.put(playerColor, bluePlayer);

    EasyMock.expect(bluePlayer.getVictoryPoints()).andReturn(playerScore);
    EasyMock.replay(bluePlayer);

    VictoryPointHelper helper = new VictoryPointHelper(playerMap);

    boolean actualResult = helper.canPlayCards(playerColor, turnState, amount);
    assertEquals(expectedResult, actualResult);

    EasyMock.verify(bluePlayer);
  }
}
