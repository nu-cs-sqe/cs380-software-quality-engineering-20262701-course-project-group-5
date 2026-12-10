package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.Constants;
import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.resource.ResourceStack;

import java.util.List;
import java.util.Map;

public class YearOfPlentyHelper extends DevelopmentHelper {
  public YearOfPlentyHelper(Map<Color, GamePlayer> players) {
    super(players);
  }

  public boolean validateYearOfPlentyRequest(List<ResourceStack> resources, Bank bank) {

    // track how many they're asking for
    int tally = 0;

    for (ResourceStack resource: resources) {

      // check bank for resources
      if (!bank.hasResources(resource)) {
        return false;
      }

      tally += resource.getSize();
    }

    return tally == Constants.YEAR_OF_PLENTY_AMOUNT;
  }

  public void performYearOfPlenty(Color player, List<ResourceStack> resources, Bank bank) throws NotEnoughInventoryException {
    if (!this.validateYearOfPlentyRequest(resources, bank)) {
      throw new NotEnoughInventoryException();
    }

    GamePlayer playerObject = this.players.get(player);

    for (ResourceStack resource: resources) {
      playerObject.addResources(resource);
      bank.removeResources(resource);
    }

  }

}
