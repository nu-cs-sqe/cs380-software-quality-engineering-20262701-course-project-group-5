package catan.game_table.domain;

import catan.game_table.domain.board.Edge;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.board.Hex;
import catan.game_table.domain.board.Vertex;

import java.util.Set;

public class GameTableHolder {
    public Dice getDice() {
        return new Dice();
    }

    public GameBoard getGameBoard() {
        Set<Hex> hexes = Set.of();
        Set<Vertex> vertices = Set.of();
        Set<Edge> edges = Set.of();
        return new GameBoard(hexes, vertices, edges);
    }
}
