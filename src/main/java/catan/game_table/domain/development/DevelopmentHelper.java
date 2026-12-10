package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.match_model.TurnState;
import catan.game_table.domain.player.GamePlayer;

import java.util.Map;

public class DevelopmentHelper {

  protected Map<Color, GamePlayer> players;

  public DevelopmentHelper(Map<Color, GamePlayer> players) {
    this.players = players;
  }

  public boolean canPlayCards(Color player, TurnState turnState, int amount) {
    boolean action_or_roll = turnState == TurnState.ACTION || turnState == TurnState.ROLL;
    return amount == 1 && action_or_roll;
  }

  public void removeCardFromInventory(Color player, DevelopmentType card) throws NotEnoughInventoryException {
    GamePlayer playerObj = players.get(player);
    playerObj.removeDevelopment(card);
  }

}
