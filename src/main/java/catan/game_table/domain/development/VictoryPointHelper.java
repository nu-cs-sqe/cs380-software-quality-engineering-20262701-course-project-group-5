package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.Constants;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.match_model.TurnState;

import java.util.Map;

public class VictoryPointHelper extends DevelopmentHelper {
  public VictoryPointHelper(Map<Color, GamePlayer> players) {
    super(players);
  }

  @Override
  public boolean canPlayCards(Color player, TurnState turnState, int amount) {
    boolean couldPlayNormally = super.canPlayCards(player, turnState, 1);

    int player_score = this.players.get(player).getVictoryPoints();

    return couldPlayNormally && amount + player_score >= Constants.VICTORY_POINT_THRESHOLD;
  }

  public void playVictoryPointCards(Color player, TurnState turnState, int amount) {
    if (!this.canPlayCards(player, turnState, amount)) {
      throw new IllegalStateException("Cannot play victory point cards at the moment");
    }

    GamePlayer player_object = this.players.get(player);

    player_object.addVictoryPoints(amount);
  }

}
