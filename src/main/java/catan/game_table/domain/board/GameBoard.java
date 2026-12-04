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

    public void produceResourcesForToken(int tokenValue) {
        requireValidTokenValue(tokenValue);
        for (Hex hex : hexes) {
            if (hex.getTokenValue() == tokenValue) {
                hex.produceResources();
            }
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

    public Set<Harbor> getHarborsFor(Color player) {
        // TODO: harbor eligibility
        return Set.of();
    }

    public Set<Vertex> getLandVertices() {
        return vertices;
    }

    public Set<Edge> getLandEdges() {
        return edges;
    }

    public Set<Hex> getLandHexes() {
        return hexes;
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

    private void createNeighbors() {
        initializeVertexConnections();
        recordAllEdgeConnections();
        makeVertexConnectionSetsUnmodifiable();
        recordAllAdjacentEdges();
    }

    private void initializeVertexConnections() {
        for (Vertex vertex : vertices) {
            adjacentVertices.put(vertex, new HashSet<>());
            incidentEdges.put(vertex, new HashSet<>());
        }
    }

    private void recordAllEdgeConnections() {
        Map<Point, Vertex> verticesByPoint = indexVerticesByPoint();
        edges.forEach(edge -> recordEdgeConnections(edge, verticesByPoint));
    }

    private Map<Point, Vertex> indexVerticesByPoint() {
        return vertices.stream().collect(toMap(Vertex::getPoint, Function.identity()));
    }

    private void recordEdgeConnections(Edge edge, Map<Point, Vertex> verticesByPoint) {
        List<Vertex> endpoints = edge.getEndpoints().stream().map(verticesByPoint::get).toList();
        endpointVertices.put(edge, Set.copyOf(endpoints));
        endpoints.forEach(vertex -> incidentEdges.get(vertex).add(edge));
        recordAdjacentVertices(endpoints.get(0), endpoints.get(1));
    }

    private void recordAdjacentVertices(Vertex first, Vertex second) {
        adjacentVertices.get(first).add(second);
        adjacentVertices.get(second).add(first);
    }

    private void makeVertexConnectionSetsUnmodifiable() {
        adjacentVertices.replaceAll((vertex, neighbors) -> Set.copyOf(neighbors));
        incidentEdges.replaceAll((vertex, incident) -> Set.copyOf(incident));
    }

    private void recordAllAdjacentEdges() {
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

    private static void requireValidTokenValue(int tokenValue) {
        if (tokenValue < MIN_TOKEN_VALUE || tokenValue > MAX_TOKEN_VALUE) {
            throw new IllegalArgumentException(String.format(
                    "Token value %d is outside the valid range [%d, %d]",
                    tokenValue, MIN_TOKEN_VALUE, MAX_TOKEN_VALUE));
        }
    }

}
