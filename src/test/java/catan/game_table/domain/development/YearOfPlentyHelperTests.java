package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.resource.*;
import org.easymock.EasyMock;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class YearOfPlentyHelperTests {

  @ParameterizedTest
  @CsvSource({
          "o2, true, true",   // asks for 2 ore, bank has enough, valid
          "o1b1, true, true", // asks for 1 ore and 1 brick, bank has enough, valid
          "o2, false, false", // asks for 2 ore, bank does not have enough, invalid
          "o1, true, false",  // asks for 1 ore, invalid
          "o2l1, true, false" // asks for 3 resources, invalid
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

  @ParameterizedTest
  @CsvSource({
          "o2, true, false",   // asks for 2 ore, bank has enough, valid
          "o1b1, true, false", // asks for 1 ore and 1 brick, bank has enough, valid
          "o2, false, true", // asks for 2 ore, bank does not have enough, invalid
          "o1, true, true",  // asks for 1 ore, invalid
          "o2l1, true, true" // asks for 3 resources, invalid
  })
  public void performYearOfPlentyTests(String resourceAsks, boolean bankHasEnough, boolean raisesException) {
    List<ResourceStack> resources = this.listOfResourcesConstruct(resourceAsks);

    GamePlayer bluePlayer = EasyMock.createMock(GamePlayer.class);
    HashMap<Color, GamePlayer> playerMap = new HashMap<>();
    Color playerColor = Color.BLUE;
    playerMap.put(playerColor, bluePlayer);

    Bank bank = EasyMock.createMock(Bank.class);

    for (ResourceStack resource: resources) {
      EasyMock.expect(bank.hasResources(resource)).andReturn(bankHasEnough);
    }

    YearOfPlentyHelper helper = new YearOfPlentyHelper(playerMap);

    if (raisesException) {
      // replay has to be called separately because easymock gets annoying about it
      EasyMock.replay(bluePlayer, bank);

      assertThrows(NotEnoughInventoryException.class, () -> helper.performYearOfPlenty(Color.BLUE, resources, bank));
    } else {
      for (ResourceStack resource: resources) {
        // check player adds resources
        bluePlayer.addResources(resource);
        EasyMock.expectLastCall();

        //check bank adds resources
        // have to do the assert does not throw because it has a checked exception
        assertDoesNotThrow(() -> bank.removeResources(resource));
        EasyMock.expectLastCall();
      }
      EasyMock.replay(bluePlayer, bank);

      assertDoesNotThrow(() -> helper.performYearOfPlenty(playerColor, resources, bank));

      EasyMock.verify(bank, bluePlayer);
    }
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
