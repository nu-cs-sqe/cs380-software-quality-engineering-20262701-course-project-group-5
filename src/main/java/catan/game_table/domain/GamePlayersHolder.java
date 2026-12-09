package catan.game_table.domain;

import catan.game_table.domain.player.GamePlayer;

public interface GamePlayersHolder {
    GamePlayer getPlayerWithColor(Color playerColor);
}
