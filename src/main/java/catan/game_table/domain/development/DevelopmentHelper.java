package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.match_model.TurnState;
import catan.game_table.domain.player.GamePlayer;

import java.util.Map;

public class DevelopmentHelper {

  public DevelopmentHelper(Map<Color, GamePlayer> players) {
  }

  public boolean canPlayCards(Color player, TurnState turnState, int amount) {
    boolean action_or_roll = turnState == TurnState.ACTION || turnState == TurnState.ROLL;
    return amount == 1 && action_or_roll;
  }

}
