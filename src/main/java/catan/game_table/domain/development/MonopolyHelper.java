package catan.game_table.domain.development;

import catan.game_table.domain.Color;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.resource.*;

import java.util.Map;

public class MonopolyHelper extends DevelopmentHelper {
  public MonopolyHelper(Map<Color, GamePlayer> players) {
    super(players);
  }

  public void monopolize(Color player, Class<? extends ResourceStack> type) {

    GamePlayer monopolizer = this.players.get(player);

    for (Color color: Color.values()) {
      if (color != player && color != Color.NONE) {
        GamePlayer other = this.players.get(color);
        ResourceStack toRemove = this.typeToConcrete(type);

        while (other.hasResources(toRemove)) {
          try {
            other.removeResources(toRemove);
            monopolizer.addResources(toRemove);
          } catch (Exception e) {
            throw new RuntimeException("Somehow remove resources doesnt properly do the same checks as remove resources");
          }
        }
      }
    }
  }


  private ResourceStack typeToConcrete(Class<? extends ResourceStack> type) {
    if (type == OreResourceStack.class) {
      return new OreResourceStack(1);
    } else if (type == LumberResourceStack.class) {
      return new LumberResourceStack(1);
    } else if (type == GrainResourceStack.class) {
      return new GrainResourceStack(1);
    } else if (type == WoolResourceStack.class) {
      return new WoolResourceStack(1);
    } else if (type == BrickResourceStack.class) {
      return new BrickResourceStack(1);
    } else {
      throw new RuntimeException("Why is there a new type of stack");
    }
  }



  // package private because it is for testing
  Map<Color, GamePlayer> getPlayers() {
    return Map.copyOf(this.players);
  }
}
