package catan.game_table.domain.match_model;

import catan.game_table.domain.Color;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.PlayerTurnQueue;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GameSetup {
  public GameSession createGame(List<PlayerData> player) {

    List<Color> colors = player.stream().map(PlayerData::color).toList();
    PlayerTurnQueue turnQueue = new PlayerTurnQueue(colors);
    HashMap<Color, GamePlayer> playerMap = new HashMap<>();

    int len = player.size();
    for (int i = 0; i < len; i++) {
      // TODO give them initial pieces
      PlayerInventory inventory = new PlayerInventory(new ArrayList<>(), new ArrayList<>(), new ArrayList<>());
      playerMap.put(colors.get(i), new GamePlayer(player.get(i), inventory));
    }

    return new GameSession(playerMap, turnQueue);
  }
}
