package catan.game_table.domain.development;

import catan.game_table.domain.Color;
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

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MonopolyHelperTests {


  // this is highkey more of an integration test
  // but it is a bit hard to unit test something with that many side effects
  // I guess I could just monitor calls to addResources/RemoveResources
  // but that doesnt check that the monopoly actually went through
  @ParameterizedTest
  @CsvSource({
          // n = nothing
          "B, g, Bn0|Wn0|On0|Rn0, Bn0|Wn0|On0|Rn0", // request grain, no one has anything
          "B, l, Bl1|Wl1|Ol1|Rl1, Bl4|Wn0|On0|Rn0", // request lumber, everyone has lumber before, only blue has lumber after
          "R, b, Bn0|Wn0|Ob2|Rn0, Bn0|Wn0|On0|Rb2", // request brick, orange has 2 brick, red has 2 brick after
          "B, o, Bo1|Wo1|Oo1|Ro1, Bo4|Wn0|On0|Rn0", // blue request ore, everyone has ore, only blue has stuff after
          "R, w, Bw1|Ww1|Ow1|Rw1, Bn0|Wn0|On0|Rw4", // red requests wool, everyone has wool, after only red has wool
          "R, g, Bw1|Ww1|Ow1|Rw1, Bw1|Ww1|Ow1|Rw1", // red requests grain, everyone has wool, everyone has wool
  })
  public void monopolizeTests(char requesterColor, char resource, String before, String after) {
    Map<Color, GamePlayer> startingPlayerStates = constructPlayerMap(before);
    Map<Color, GamePlayer> endingPlayerStates = constructPlayerMap(after);
    Color requester = letterToColor(requesterColor);


    MonopolyHelper monopolyHelper = new MonopolyHelper(startingPlayerStates);


    monopolyHelper.monopolize(requester, letterToResource(resource, 1).getClass());

    Map<Color, GamePlayer> actualAfter = monopolyHelper.getPlayers();

    // the default .equals compares pointers, so I have to do the comparison manually
    for (Color color : Color.values()) {
      if (color != Color.NONE) {
        GamePlayer expected = endingPlayerStates.get(color);
        GamePlayer actual = actualAfter.get(color);

        assertTrue(expected.equals(actual));
      }
    }
  }

  private static Color letterToColor(char letter) {
    return switch (letter) {
      case 'B' -> Color.BLUE;
      case 'R' -> Color.RED;
      case 'W' -> Color.WHITE;
      case 'O' -> Color.ORANGE;
      default -> Color.NONE;
    };
  }

  private static ResourceStack letterToResource(char letter, int amount) {
    return switch (letter) {
      case 'o' -> new OreResourceStack(amount);
      case 'b' -> new BrickResourceStack(amount);
      case 'w' -> new WoolResourceStack(amount);
      case 'g' -> new GrainResourceStack(amount);
      case 'l' -> new LumberResourceStack(amount);
      default -> EasyMock.createMock(ResourceStack.class);
    };
  }

  private static HashMap<Color, GamePlayer> constructPlayerMap(String inventoryDesc) {
    String[] playerList = inventoryDesc.split("\\|");

    HashMap<Color, GamePlayer> result = new HashMap<>();

    for (String rawPlayer: playerList) {
      Color color = letterToColor(rawPlayer.charAt(0));

      char resource = rawPlayer.charAt(1);
      int amount = rawPlayer.charAt(2) - '0';

      List<ResourceStack> stacksToAdd = List.of(letterToResource(resource, amount));

      // if I add a mocked thing it messes up the equals comparison between the lists
      if (resource == 'n') {
        stacksToAdd = List.of();
      }

      PlayerInventory inventory = new PlayerInventory(
              new ArrayList<>(),
              stacksToAdd,
              new ArrayList<>()
      );

      GamePlayer player = new GamePlayer(new PlayerData(color, ""), inventory);

      result.put(color, player);
    }

    return result;
  }

}
