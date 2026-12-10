package catan.game_table.domain;

import catan.game_table.domain.player.GamePlayer;

import java.util.Map;

public interface GamePlayersHolder {
    GamePlayer getPlayerWithColor(Color playerColor);

    Map<Color, GamePlayer> getPlayers();
}
