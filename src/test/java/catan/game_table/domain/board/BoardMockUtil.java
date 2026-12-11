package catan.game_table.domain.board;

import catan.game_table.domain.Color;
import catan.game_table.domain.piece.*;
import org.easymock.EasyMock;

import java.util.*;

public class BoardMockUtil {

    public static Piece makePieceMock(PieceType pieceType, Color color) {

        Class<? extends Piece> pieceClass;
        switch (pieceType) {
            case SETTLEMENT -> pieceClass = Settlement.class;
            case CITY -> pieceClass = City.class;
            case ROAD -> pieceClass = Road.class;
            case HARBOR -> pieceClass = Harbor.class;
            case ROBBER -> pieceClass = Robber.class;
            default -> throw new RuntimeException();
        }

        Piece piece = EasyMock.createMock(pieceClass);
        PieceData pieceData = EasyMock.createMock(PieceData.class);

        EasyMock.expect(piece.getPieceData()).andStubReturn(pieceData);
        EasyMock.expect(pieceData.getColor()).andStubReturn(color);
        EasyMock.expect(pieceData.getPieceType()).andStubReturn(pieceType);
        EasyMock.replay(piece, pieceData);

        return piece;

    }

    public static Map<String, Vertex> makeVertexMocks(Set<String> vertexNames, Map<String, List<Piece>> vertexPieces) {

        Map<String, Vertex> vertexMocks = new HashMap<>();

        for (String vertexName : vertexNames) {
            Vertex vertex = EasyMock.createMock(Vertex.class);
            vertexMocks.put(vertexName, vertex);

            List<Piece> expectedPieces;
            if (vertexPieces.containsKey(vertexName)) {
                expectedPieces = vertexPieces.get(vertexName);
            } else {
                expectedPieces = List.of();
            }
            EasyMock.expect(vertex.getPieces()).andStubReturn(expectedPieces);

            EasyMock.expect(vertex.getLocationType()).andStubReturn(LocationType.VERTEX);

            EasyMock.replay(vertex);
        }

        return vertexMocks;

    }

    public static Map<Set<String>, Edge> makeEdgeMocks(Set<Set<String>> edgeNamePairs, Map<Set<String>, List<Piece>> edgePieces) {

        Map<Set<String>, Edge> edgeMocks = new HashMap<>();

        for (Set<String> edgeNamePair : edgeNamePairs) {
            Edge edge = EasyMock.createMock(Edge.class);
            edgeMocks.put(edgeNamePair, edge);

            List<Piece> expectedPieces;
            if (edgePieces.containsKey(edgeNamePair)) {
                expectedPieces = edgePieces.get(edgeNamePair);
            } else {
                expectedPieces = List.of();
            }
            EasyMock.expect(edge.getPieces()).andStubReturn(expectedPieces);

            EasyMock.expect(edge.getLocationType()).andStubReturn(LocationType.EDGE);

            EasyMock.replay(edge);
        }

        return edgeMocks;

    }

    public static GameBoard makeGameBoardMock(Map<String, Vertex> vertexMap, Map<Set<String>, Edge> edgeMap) {
        return makeGameBoardMock(vertexMap, edgeMap, true);
    }

    public static GameBoard makeGameBoardMock(GameBoard mock, Map<String, Vertex> vertexMap, Map<Set<String>, Edge> edgeMap) {
        return makeGameBoardMock(mock, vertexMap, edgeMap, true);
    }

    public static GameBoard makeGameBoardMock(Map<String, Vertex> vertexMap, Map<Set<String>, Edge> edgeMap, boolean autoReplay) {

        GameBoard gameBoard = EasyMock.createMock(GameBoard.class);

        Set<Vertex> landVertices = new HashSet<>(vertexMap.values());
        EasyMock.expect(gameBoard.getLandVertices()).andStubReturn(landVertices);

        Set<Edge> landEdges = new HashSet<>(edgeMap.values());
        EasyMock.expect(gameBoard.getLandEdges()).andStubReturn(landEdges);

        Set<String> vertexNames = vertexMap.keySet();
        Set<Set<String>> edgeNamePairs = edgeMap.keySet();

        CreateVertexConnectionExpectationsParameters vertexParameters = new CreateVertexConnectionExpectationsParameters(
                vertexMap,
                edgeMap,
                vertexNames,
                gameBoard
        );
        createVertexConnectionExpectations(vertexParameters);

        CreateEdgeConnectionExpectationsParameters edgeParameters = new CreateEdgeConnectionExpectationsParameters(
                vertexMap,
                edgeMap,
                edgeNamePairs,
                gameBoard
        );
        createEdgeConnectionExpectations(edgeParameters);

        if (autoReplay) {
            EasyMock.replay(gameBoard);
        }

        return gameBoard;

    }

    public static GameBoard makeGameBoardMock(GameBoard mock, Map<String, Vertex> vertexMap, Map<Set<String>, Edge> edgeMap, boolean autoReplay) {

        Set<Vertex> landVertices = new HashSet<>(vertexMap.values());
        EasyMock.expect(mock.getLandVertices()).andStubReturn(landVertices);

        Set<Edge> landEdges = new HashSet<>(edgeMap.values());
        EasyMock.expect(mock.getLandEdges()).andStubReturn(landEdges);

        Set<String> vertexNames = vertexMap.keySet();
        Set<Set<String>> edgeNamePairs = edgeMap.keySet();

        CreateVertexConnectionExpectationsParameters vertexParameters = new CreateVertexConnectionExpectationsParameters(
                vertexMap,
                edgeMap,
                vertexNames,
                mock
        );
        createVertexConnectionExpectations(vertexParameters);

        CreateEdgeConnectionExpectationsParameters edgeParameters = new CreateEdgeConnectionExpectationsParameters(
                vertexMap,
                edgeMap,
                edgeNamePairs,
                mock
        );
        createEdgeConnectionExpectations(edgeParameters);

        if (autoReplay) {
            EasyMock.replay(mock);
        }

        return mock;

    }

    public static Set<Vertex> filterVerticesWithNames(Set<String> vertexNames, Map<String, Vertex> vertexMap) {
        Set<Vertex> filteredVertices = new HashSet<>();
        for (String vertexName : vertexNames) {
            if (vertexMap.containsKey(vertexName)) {
                filteredVertices.add(vertexMap.get(vertexName));
            }
        }
        return filteredVertices;
    }

    public static Set<Edge> filterEdgesWithNames(Set<Set<String>> edgeNamePairs, Map<Set<String>, Edge> edgeMap) {
        Set<Edge> filteredEdges = new HashSet<>();
        for (Set<String> edgeNamePair : edgeNamePairs) {
            if (edgeMap.containsKey(edgeNamePair)) {
                filteredEdges.add(edgeMap.get(edgeNamePair));
            }
        }
        return filteredEdges;
    }

    private static void createVertexConnectionExpectations(CreateVertexConnectionExpectationsParameters parameters) {
        Map<String, Vertex> vertexMap = parameters.vertexMap;
        Map<Set<String>, Edge> edgeMap = parameters.edgeMap;
        Set<String> vertexNames = parameters.vertexNames;
        GameBoard gameBoard = parameters.gameBoard;

        for (String vertexName : vertexNames) {

            Vertex vertex = vertexMap.get(vertexName);

            Set<Vertex> neighboringVertices = new HashSet<>();
            Set<Edge> connectingEdges = new HashSet<>();

            ConstructSingleVertexConnectorSetsParameters nextParameters = new ConstructSingleVertexConnectorSetsParameters(
                    vertexMap,
                    edgeMap,
                    vertexName,
                    neighboringVertices,
                    connectingEdges
            );
            constructSingleVertexConnectorSets(nextParameters);

            EasyMock.expect(gameBoard.getAdjacentVertices(vertex)).andStubReturn(neighboringVertices);
            EasyMock.expect(gameBoard.getIncidentEdges(vertex)).andStubReturn(connectingEdges);

        }
    }

    private static void createEdgeConnectionExpectations(CreateEdgeConnectionExpectationsParameters parameters) {
        Map<String, Vertex> vertexMap = parameters.vertexMap;
        Map<Set<String>, Edge> edgeMap = parameters.edgeMap;
        Set<Set<String>> edgeNamePairs = parameters.edgeNamePairs;
        GameBoard gameBoard = parameters.gameBoard;

        for (Set<String> edgeNamePair : edgeNamePairs) {

            Edge edge = edgeMap.get(edgeNamePair);

            Set<Edge> connectingEdges = new HashSet<>();
            Set<Vertex> neighboringVertices = new HashSet<>();

            ConstructSingleEdgeConnectorSetsParameters nextParameters = new ConstructSingleEdgeConnectorSetsParameters(
                    vertexMap,
                    edgeMap,
                    edgeNamePair,
                    neighboringVertices,
                    connectingEdges
            );
            constructSingleEdgeConnectorSets(nextParameters);

            EasyMock.expect(gameBoard.getEndpointVertices(edge)).andStubReturn(neighboringVertices);
            EasyMock.expect(gameBoard.getAdjacentEdges(edge)).andStubReturn(connectingEdges);

        }
    }

    private static void constructSingleVertexConnectorSets(ConstructSingleVertexConnectorSetsParameters parameters) {
        Map<String, Vertex> vertexMap = parameters.vertexMap;
        Map<Set<String>, Edge> edgeMap = parameters.edgeMap;
        String vertexName = parameters.vertexName;
        Set<Vertex> neighboringVertices = parameters.neighboringVertices;
        Set<Edge> connectingEdges = parameters.connectingEdges;

        Vertex vertex = vertexMap.get(vertexName);

        for (Map.Entry<Set<String>, Edge> edgeEntry : edgeMap.entrySet()) {
            Set<String> endpointVertexNames = edgeEntry.getKey();
            AddVertexConnectorsToSetsParameters nextParameters = new AddVertexConnectorsToSetsParameters(
                    vertexMap,
                    vertexName,
                    neighboringVertices,
                    connectingEdges,
                    edgeEntry,
                    endpointVertexNames,
                    vertex
            );
            addVertexConnectorsToSets(nextParameters);
        }
    }

    private static void constructSingleEdgeConnectorSets(ConstructSingleEdgeConnectorSetsParameters parameters) {
        Map<String, Vertex> vertexMap = parameters.vertexMap;
        Map<Set<String>, Edge> edgeMap = parameters.edgeMap;
        Set<String> edgeNamePair = parameters.edgeNamePair;
        Set<Vertex> neighboringVertices = parameters.neighboringVertices;
        Set<Edge> connectingEdges = parameters.connectingEdges;

        Edge edge = edgeMap.get(edgeNamePair);

        for (String endpointVertexName : edgeNamePair) {
            AddEdgeConnectorsToSetsParameters nextParameters = new AddEdgeConnectorsToSetsParameters(
                    vertexMap,
                    edgeMap,
                    neighboringVertices,
                    connectingEdges,
                    endpointVertexName,
                    edge
            );
            addEdgeConnectorsToSets(nextParameters);
        }
    }

    private static void addVertexConnectorsToSets(AddVertexConnectorsToSetsParameters parameters) {
        Map<String, Vertex> vertexMap = parameters.vertexMap;
        String vertexName = parameters.vertexName;
        Set<Vertex> neighboringVertices = parameters.neighboringVertices;
        Set<Edge> connectingEdges = parameters.connectingEdges;
        Map.Entry<Set<String>, Edge> edgeEntry = parameters.edgeEntry;
        Set<String> endpointVertexNames = parameters.endpointVertexNames;
        Vertex vertex = parameters.vertex;

        if (endpointVertexNames.contains(vertexName)) {
            for (String endpointVertexName : endpointVertexNames) {
                neighboringVertices.add(vertexMap.get(endpointVertexName));
            }
            neighboringVertices.remove(vertex);

            connectingEdges.add(edgeEntry.getValue());
        }
    }

    private static void addEdgeConnectorsToSets(AddEdgeConnectorsToSetsParameters parameters) {
        Map<String, Vertex> vertexMap = parameters.vertexMap;
        Map<Set<String>, Edge> edgeMap = parameters.edgeMap;
        Set<Vertex> neighboringVertices = parameters.neighboringVertices;
        Set<Edge> connectingEdges = parameters.connectingEdges;
        String endpointVertexName = parameters.endpointVertexName;
        Edge edge = parameters.edge;

        neighboringVertices.add(vertexMap.get(endpointVertexName));

        for (Map.Entry<Set<String>, Edge> edgeEntry : edgeMap.entrySet()) {
            Set<String> otherEdgeNamePair = edgeEntry.getKey();
            if (otherEdgeNamePair.contains(endpointVertexName)) {
                connectingEdges.add(edgeMap.get(otherEdgeNamePair));
            }
            connectingEdges.remove(edge);
        }
    }

    private record CreateVertexConnectionExpectationsParameters(
            Map<String, Vertex> vertexMap,
            Map<Set<String>, Edge> edgeMap,
            Set<String> vertexNames,
            GameBoard gameBoard
    ) {
    }

    private record CreateEdgeConnectionExpectationsParameters(
            Map<String, Vertex> vertexMap,
            Map<Set<String>, Edge> edgeMap,
            Set<Set<String>> edgeNamePairs,
            GameBoard gameBoard
    ) {
    }

    private record ConstructSingleVertexConnectorSetsParameters(
            Map<String, Vertex> vertexMap,
            Map<Set<String>, Edge> edgeMap,
            String vertexName,
            Set<Vertex> neighboringVertices,
            Set<Edge> connectingEdges
    ) {
    }

    private record ConstructSingleEdgeConnectorSetsParameters(
            Map<String, Vertex> vertexMap,
            Map<Set<String>, Edge> edgeMap,
            Set<String> edgeNamePair,
            Set<Vertex> neighboringVertices,
            Set<Edge> connectingEdges
    ) {
    }

    private record AddVertexConnectorsToSetsParameters(
            Map<String, Vertex> vertexMap,
            String vertexName,
            Set<Vertex> neighboringVertices,
            Set<Edge> connectingEdges,
            Map.Entry<Set<String>, Edge> edgeEntry,
            Set<String> endpointVertexNames,
            Vertex vertex
    ) {
    }

    private record AddEdgeConnectorsToSetsParameters(
            Map<String, Vertex> vertexMap,
            Map<Set<String>, Edge> edgeMap,
            Set<Vertex> neighboringVertices,
            Set<Edge> connectingEdges,
            String endpointVertexName,
            Edge edge
    ) {
    }

}
