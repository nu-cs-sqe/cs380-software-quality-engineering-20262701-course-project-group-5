package catan.game_table.domain.board;

import catan.game_table.domain.Color;
import catan.game_table.domain.piece.Harbor;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.PieceData;
import catan.mvc_util.Observed;

import java.util.*;
import java.util.function.Function;

import static java.util.stream.Collectors.toMap;

public class GameBoard extends Observed {
    private final Set<Hex> hexes;
    private static final int MIN_TOKEN_VALUE = 2;
    private static final int MAX_TOKEN_VALUE = 12;

    private final Set<Vertex> vertices;
    private final Set<Edge> edges;
    private final Map<Vertex, Set<Vertex>> adjacentVertices = new HashMap<>();
    private final Map<Edge, Set<Vertex>> endpointVertices = new HashMap<>();
    private final Map<Vertex, Set<Edge>> incidentEdges = new HashMap<>();
    private final Map<Edge, Set<Edge>> adjacentEdges = new HashMap<>();

    public GameBoard(Set<Hex> hexes, Set<Vertex> vertices, Set<Edge> edges) {
        this.hexes = Set.copyOf(hexes);
        this.vertices = Set.copyOf(vertices);
        this.edges = Set.copyOf(edges);
        createNeighbors();
    }

    private void createNeighbors() {
        for (Vertex vertex : vertices) {
            adjacentVertices.put(vertex, new HashSet<>());
            incidentEdges.put(vertex, new HashSet<>());
        }
        Map<Point, Vertex> vertexAt = indexVerticesByPoint();
        edges.forEach(edge -> linkEndpointsOf(edge, vertexAt));
        adjacentVertices.replaceAll((vertex, neighbors) -> Set.copyOf(neighbors));
        incidentEdges.replaceAll((vertex, incident) -> Set.copyOf(incident));
        edges.forEach(this::recordAdjacentEdges);
    }

    private void recordAdjacentEdges(Edge edge) {
        Set<Edge> adjacent = new HashSet<>();
        for (Vertex endpoint : endpointVertices.get(edge)) {
            adjacent.addAll(incidentEdges.get(endpoint));
        }
        adjacent.remove(edge);
        adjacentEdges.put(edge, Set.copyOf(adjacent));
    }

    private Map<Point, Vertex> indexVerticesByPoint() {
        return vertices.stream().collect(toMap(Vertex::getPoint, Function.identity()));
    }

    private void linkEndpointsOf(Edge edge, Map<Point, Vertex> vertexAt) {
        List<Vertex> ends = edge.getEndpoints().stream().map(vertexAt::get).toList();
        endpointVertices.put(edge, Set.copyOf(ends));
        ends.forEach(vertex -> incidentEdges.get(vertex).add(edge));
        link(ends.get(0), ends.get(1));
    }

    private void link(Vertex first, Vertex second) {
        adjacentVertices.get(first).add(second);
        adjacentVertices.get(second).add(first);
    }

    public Set<Vertex> getNeighbors(Vertex vertex) {
        return getAdjacentVertices(vertex);
    }

    public Set<Harbor> getHarborsFor(Color player) {
        // TODO: harbor eligibility
        return Set.of();
    }

    public void produceResourcesForToken(int tokenValue) {
        requireValidTokenValue(tokenValue);
        for (Hex hex : hexes) {
            if (hex.getTokenValue() == tokenValue) {
                hex.produceResources();
            }
        }
    }

    private static void requireValidTokenValue(int tokenValue) {
        if (tokenValue < MIN_TOKEN_VALUE || tokenValue > MAX_TOKEN_VALUE) {
            throw new IllegalArgumentException(String.format(
                    "Token value %d is outside the valid range [%d, %d]",
                    tokenValue, MIN_TOKEN_VALUE, MAX_TOKEN_VALUE));
        }
    }

    public void addPieceAtLocation(Piece piece, Location location) {
        location.addPiece(piece);
        notifyObservers();
    }

    public void removePieceFromLocation(PieceData pieceData, Location location) {
        if (!location.holdsPieceWithData(pieceData)) {
            return;
        }
        location.removePieceWithData(pieceData);
        notifyObservers();
    }

    public Set<Vertex> getLandVertices() {
        return null; // TODO
    }

    public Set<Edge> getLandEdges() {
        return null; // TODO
    }

    public Set<Hex> getLandHexes() {
        return null; // TODO
    }

    public Set<Vertex> getAdjacentVertices(Vertex vertex) {
        return adjacentVertices.get(vertex);
    }

    public Set<Vertex> getEndpointVertices(Edge edge) {
        return endpointVertices.get(edge);
    }

    public Set<Edge> getIncidentEdges(Vertex vertex) {
        return incidentEdges.get(vertex);
    }

    public Set<Edge> getAdjacentEdges(Edge edge) {
        return adjacentEdges.get(edge);
    }

}
