package catan.game_table.domain.award;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePlayersHolder;
import catan.game_table.domain.board.Edge;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.PieceData;
import catan.game_table.domain.piece.PieceType;

import java.util.*;

public class LongestRoadHelper {

    private static final int MINIMUM_LONGEST_ROAD_LENGTH = 5;

    private final GameBoard gameBoard;
    private final GamePlayersHolder gamePlayersHolder;
    private final Map<Color, Integer> currentLongestRoad;

    private Color currentLongestRoadHolder;
    private Color previousLongestRoadHolder;

    private int tempLongestRoad;

    public LongestRoadHelper(GameBoard gameBoard, GamePlayersHolder gamePlayersHolder) {
        this.gameBoard = gameBoard;
        this.gamePlayersHolder = gamePlayersHolder;
        this.currentLongestRoad = new HashMap<>();
        this.currentLongestRoadHolder = Color.NONE;
        this.previousLongestRoadHolder = Color.NONE;
        gamePlayersHolder.getPlayers().forEach((color, player) -> currentLongestRoad.put(color, 0));
    }

    public void updateLongestRoad() {

        calculateLongestRoadForPlayers();

        List<Color> longestRoadColors = getPlayersColorsWithCurrentLongestRoad();
        longestRoadColors.removeIf(color -> !playerMeetsMinimumForLongestRoad(color));

        if (longestRoadColors.size() == 1) {
            transferLongestRoadToPlayer(longestRoadColors.getFirst());
        }

    }

    public boolean longestRoadChanged() {
        return currentLongestRoadHolder != previousLongestRoadHolder;
    }

    private void calculateLongestRoadForPlayers() {
        gamePlayersHolder.getPlayers().forEach((color, player) -> calculateLongestRoadForPlayer(color));
    }

    private List<Color> getPlayersColorsWithCurrentLongestRoad() {

        List<Color> currentLongestColors = new ArrayList<>();

        int longestLength = 0;

        for (Map.Entry<Color, Integer> playerEntry : currentLongestRoad.entrySet()) {
            if (playerEntry.getValue() > longestLength) {
                currentLongestColors.clear();
                currentLongestColors.add(playerEntry.getKey());
                longestLength = playerEntry.getValue();
            } else if (playerEntry.getValue() >= longestLength) {
                currentLongestColors.add(playerEntry.getKey());
            }
        }

        return currentLongestColors;

    }

    private boolean playerMeetsMinimumForLongestRoad(Color playerColor) {
        return currentLongestRoad.getOrDefault(playerColor, 0) >= MINIMUM_LONGEST_ROAD_LENGTH;
    }

    private void transferLongestRoadToPlayer(Color playerColor) {

        gamePlayersHolder.getPlayers().forEach((color, player) -> {
            if (color == playerColor) {
                player.addAward(new LongestRoadAward());
            } else {
                player.removeAward(new LongestRoadAward());
            }
        });

        previousLongestRoadHolder = currentLongestRoadHolder;
        currentLongestRoadHolder = playerColor;

    }

    private void calculateLongestRoadForPlayer(Color playerColor) {

        Set<Edge> remainingEdges = new HashSet<>(gameBoard.getLandEdges());
        Set<Edge> visitedEdges = new HashSet<>();

        for (Edge edge : remainingEdges) {

            tempLongestRoad = 0;

            if (visitedEdges.contains(edge)) {
                continue;
            }

            if (edgeHasRoadOfColor(edge, playerColor)) {
                checkEdgeForPlayerColor(edge, visitedEdges, playerColor);
            } else {
                visitedEdges.add(edge);
            }

            currentLongestRoad.computeIfPresent(playerColor, (key, currentLength) -> {
                return Math.max(currentLength, tempLongestRoad);
            });

        }

    }

    private boolean edgeHasRoadOfColor(Edge edge, Color pieceColor) {
        List<Piece> pieces = edge.getPieces();
        for (Piece piece : pieces) {
            PieceData existingPieceData = piece.getPieceData();
            PieceType existingPieceType = existingPieceData.getPieceType();
            Color existingPieceColor = existingPieceData.getColor();
            if (existingPieceType == PieceType.ROAD && pieceColor == existingPieceColor) {
                return true;
            }
        }
        return false;
    }

    private void checkEdgeForPlayerColor(Edge edge, Set<Edge> visitedEdges, Color playerColor) {

        visitedEdges.add(edge);

        if (edgeHasRoadOfColor(edge, playerColor)) {

            tempLongestRoad++;

            Set<Edge> adjacentEdges = gameBoard.getAdjacentEdges(edge);
            adjacentEdges.removeAll(visitedEdges);

            for (Edge adjacentEdge : adjacentEdges) {
                checkEdgeForPlayerColor(adjacentEdge, visitedEdges, playerColor);
            }

        }

    }

}
