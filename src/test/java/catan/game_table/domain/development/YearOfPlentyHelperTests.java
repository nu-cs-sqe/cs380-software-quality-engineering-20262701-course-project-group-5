package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.bank.Bank;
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

public class YearOfPlentyHelperTests {

  @ParameterizedTest
  @CsvSource({
          "o2, true, true",
          "o1b1, true, true",
          "o2, false, false",
          "o1, true, false",
          "o2l1, true, false"
  })
  public void validateYearOfPlentyRequest_tests(String resourceAsks, boolean bankHasEnough, boolean expectedResult) {
    List<ResourceStack> resources = this.listOfResourcesConstruct(resourceAsks);
    HashMap<Color, GamePlayer> playerMap = EasyMock.createMock(HashMap.class);

    Bank bank = EasyMock.createMock(Bank.class);

    for (ResourceStack resource: resources) {
      EasyMock.expect(bank.hasResources(resource)).andReturn(bankHasEnough);
    }

    EasyMock.replay(bank);

    YearOfPlentyHelper helper = new YearOfPlentyHelper(playerMap);

    boolean actualResult = helper.validateYearOfPlentyRequest(resources, bank);

    assertEquals(expectedResult, actualResult);

    EasyMock.verify(bank);

  }


  private List<ResourceStack> listOfResourcesConstruct(String construct) {
    List<ResourceStack> res = new ArrayList<>();

    if (construct.length() % 2 != 0) {
      throw new IllegalArgumentException("must have even nuber of characters");
    }

    int len = construct.length();

    for (int i = 0; i < len; i += 2) {
      char type = construct.charAt(i);
      int amount = construct.charAt(i + 1) - '0';

      switch (type) {
        case 'l':
          res.add(new LumberResourceStack(amount));
          break;
        case 'o':
          res.add(new OreResourceStack(amount));
          break;
        case 'b':
          res.add(new BrickResourceStack(amount));
          break;
        case 'g':
          res.add(new GrainResourceStack(amount));
          break;
        case 'w':
          res.add(new WoolResourceStack(amount));
          break;
        default:
          break;
      }
    }

    return res;
  }
}
