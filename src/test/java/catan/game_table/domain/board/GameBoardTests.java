package catan.game_table.domain.board;

import catan.game_table.domain.Color;
import catan.game_table.domain.piece.*;
import catan.mvc_util.Observer;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class GameBoardTests {

    private static GameBoard boardWithHexes(Hex... hexes) {
        return new GameBoard(
                new LinkedHashSet<>(List.of(hexes)),
                Set.of(),
                Set.of());
    }

    private static Hex hexExpectedToProduce(int tokenValue) {
        Hex hex = EasyMock.createMock(Hex.class);
        EasyMock.expect(hex.getTokenValue()).andStubReturn(tokenValue);
        hex.produceResources();
        EasyMock.expectLastCall();
        EasyMock.replay(hex);
        return hex;
    }

    private static Hex hexNotExpectedToProduce(int tokenValue) {
        Hex hex = EasyMock.createMock(Hex.class);
        EasyMock.expect(hex.getTokenValue()).andStubReturn(tokenValue);
        EasyMock.replay(hex);
        return hex;
    }

    private static final int NO_TOKEN = 0;
    private static final int ROLLED_TOKEN = 8;
    private static final int[] LAND_HEX_TOKENS = {
            2, 3, 3, 4, 4, 5, 5, 6, 6,
            NO_TOKEN, // desert
            8, 8, 9, 9, 10, 10, 11, 11, 12
    };

    private static List<Hex> fullBoardHexes() {
        List<Hex> hexes = new ArrayList<>();
        for (int token : LAND_HEX_TOKENS) {
            if (token == ROLLED_TOKEN) {
                hexes.add(hexExpectedToProduce(token));
            } else {
                hexes.add(hexNotExpectedToProduce(token));
            }
        }
        return hexes;
    }

    private static Observer observerExpectingOneUpdate() {
        Observer observer = EasyMock.createMock(Observer.class);
        observer.update();
        EasyMock.expectLastCall();
        EasyMock.replay(observer);
        return observer;
    }

    private static void assertLocationIsToldToAdd(Piece piece, Location location) {
        location.addPiece(piece);
        EasyMock.expectLastCall();
        EasyMock.replay(piece, location);

        boardWithHexes().addPieceAtLocation(piece, location);

        EasyMock.verify(location);
    }

    private static final PieceData SETTLEMENT_DATA = new PieceData(Color.RED, PieceType.SETTLEMENT);
    private static final PieceData ROAD_DATA = new PieceData(Color.RED, PieceType.ROAD);
    private static final PieceData HARBOR_DATA = new PieceData(Color.NONE, PieceType.HARBOR);
    private static final PieceData ROBBER_DATA = new PieceData(Color.NONE, PieceType.ROBBER);

    private static void assertPieceIsRemovedAndObserversNotified(Location location, PieceData data) {
        EasyMock.expect(location.holdsPieceWithData(data)).andStubReturn(true);
        location.removePieceWithData(data);
        EasyMock.expectLastCall();
        EasyMock.replay(location);
        Observer observer = observerExpectingOneUpdate();
        GameBoard board = boardWithHexes();
        board.addObserver(observer);

        board.removePieceFromLocation(data, location);

        EasyMock.verify(location, observer);
    }

    private static void assertLocationIsToldToRemove(Location location, PieceData data) {
        EasyMock.expect(location.holdsPieceWithData(data)).andStubReturn(true);
        location.removePieceWithData(data);
        EasyMock.expectLastCall();
        EasyMock.replay(location);

        boardWithHexes().removePieceFromLocation(data, location);

        EasyMock.verify(location);
    }

    private static void assertNothingRemoved(Location location, PieceData data) {
        EasyMock.expect(location.holdsPieceWithData(data)).andStubReturn(false);
        EasyMock.replay(location);

        boardWithHexes().removePieceFromLocation(data, location);

        EasyMock.verify(location);
    }

    private static GameBoard boardWithVerticesAndEdges(Set<Vertex> vertices, Set<Edge> edges) {
        return new GameBoard(Set.of(), vertices, edges);
    }

    private static final Point pointA = new Point(0, 0);
    private static final Point pointB = new Point(1, 0);
    private static final Point pointC = new Point(2, 0);
    private static final Point pointD = new Point(3, 0);
    private static final Point pointE = new Point(4, 0);
    private static final Point pointF = new Point(5, 0);
    private static final Point pointG = new Point(6, 0);
    private static final Point pointH = new Point(7, 0);
    private static final Point pointI = new Point(8, 0);
    private static final Point pointJ = new Point(9, 0);

    private static Vertex vertexAt(Point point) {
        Vertex vertex = EasyMock.createMock(Vertex.class);
        EasyMock.expect(vertex.getPoint()).andStubReturn(point);
        EasyMock.replay(vertex);
        return vertex;
    }

    private static Edge edgeBetween(Point first, Point second) {
        return edgeJoining(Set.of(first, second));
    }

    private static Edge edgeJoining(Set<Point> endpoints) {
        Edge edge = EasyMock.createMock(Edge.class);
        EasyMock.expect(edge.getEndpoints()).andStubReturn(endpoints);
        EasyMock.replay(edge);
        return edge;
    }

    @SafeVarargs
    private static <T> Set<T> orderedSetOf(T... items) {
        return new LinkedHashSet<>(List.of(items));
    }

    private static final int[][] CORNER_OFFSETS = {
            {0, -2}, {1, -1}, {1, 1},
            {0, 2}, {-1, 1}, {-1, -1}
    };

    private static long cornersWithNeighborCount(
            GameBoard board, java.util.Collection<Vertex> vertices, int count) {
        return vertices.stream()
                .filter(vertex -> board.getAdjacentVertices(vertex).size() == count)
                .count();
    }

    private static Set<Set<Point>> landEndpointPairs() {
        int[][] hexCenters = {
                {-2, -6}, {0, -6}, {2, -6},
                {-3, -3}, {-1, -3}, {1, -3}, {3, -3},
                {-4,  0}, {-2,  0}, {0,  0}, {2,  0}, {4,  0},
                {-3,  3}, {-1,  3}, {1,  3}, {3,  3},
                {-2,  6}, {0,  6}, {2,  6}
        };

        Set<Set<Point>> pairs = new LinkedHashSet<>();
        for (int[] center : hexCenters) {
            addRingPairs(pairs, cornersOfHexAt(center[0], center[1]));
        }
        return pairs;
    }

    private static List<Point> cornersOfHexAt(int centerX, int centerY) {
        List<Point> corners = new ArrayList<>();
        for (int[] offset : CORNER_OFFSETS) {
            corners.add(new Point(centerX + offset[0], centerY + offset[1]));
        }
        return corners;
    }

    private static void addRingPairs(Set<Set<Point>> pairs, List<Point> corners) {
        for (int i = 0; i < corners.size(); i++) {
            Point first = corners.get(i);
            Point second = corners.get((i + 1) % corners.size());
            pairs.add(Set.of(first, second));
        }
    }

    // constructor tests

    @Test
    void Constructor_OnTwoRings_GetAdjacentVerticesReturnsNeighborsOfTwoVertices() {
        Vertex vertexA = vertexAt(pointA);
        Vertex vertexB = vertexAt(pointB);
        Vertex vertexC = vertexAt(pointC);
        Vertex vertexD = vertexAt(pointD);
        Vertex vertexF = vertexAt(pointF);
        Vertex vertexJ = vertexAt(pointJ);
        GameBoard board = boardWithVerticesAndEdges(
                Set.of(vertexA, vertexB, vertexC, vertexD, vertexAt(pointE), vertexF,
                        vertexAt(pointG), vertexAt(pointH), vertexAt(pointI), vertexJ),
                Set.of(edgeBetween(pointA, pointB), edgeBetween(pointB, pointC), edgeBetween(pointC, pointD),
                        edgeBetween(pointD, pointE), edgeBetween(pointE, pointF), edgeBetween(pointF, pointA),
                        edgeBetween(pointD, pointG), edgeBetween(pointG, pointH), edgeBetween(pointH, pointI),
                        edgeBetween(pointI, pointJ), edgeBetween(pointJ, pointC)));

        Set<Vertex> neighborsOfA = board.getAdjacentVertices(vertexA);
        assertEquals(Set.of(vertexB, vertexF), neighborsOfA);
        assertEquals(Set.of(vertexB, vertexD, vertexJ), board.getAdjacentVertices(vertexC));
        assertThrows(UnsupportedOperationException.class, neighborsOfA::clear);
    }

    @Test
    void Constructor_OnTwoRings_GetEndpointVerticesReturnsEndpointsOfBothEdges() {
        Vertex vertexA = vertexAt(pointA);
        Vertex vertexB = vertexAt(pointB);
        Vertex vertexC = vertexAt(pointC);
        Vertex vertexD = vertexAt(pointD);
        Edge edgeAB = edgeBetween(pointA, pointB);
        Edge edgeCD = edgeBetween(pointC, pointD);
        GameBoard board = boardWithVerticesAndEdges(
                Set.of(vertexA, vertexB, vertexC, vertexD, vertexAt(pointE), vertexAt(pointF), vertexAt(pointG),
                        vertexAt(pointH), vertexAt(pointI), vertexAt(pointJ)),
                Set.of(edgeAB, edgeBetween(pointB, pointC), edgeCD,
                        edgeBetween(pointD, pointE), edgeBetween(pointE, pointF),
                        edgeBetween(pointF, pointA), edgeBetween(pointD, pointG),
                        edgeBetween(pointG, pointH), edgeBetween(pointH, pointI),
                        edgeBetween(pointI, pointJ), edgeBetween(pointJ, pointC)));

        assertEquals(Set.of(vertexA, vertexB), board.getEndpointVertices(edgeAB));
        assertEquals(Set.of(vertexC, vertexD), board.getEndpointVertices(edgeCD));
    }

    @Test
    void Constructor_OnTwoRings_GetIncidentEdgesReturnsEdgesAtBothVertices() {
        Vertex vertexA = vertexAt(pointA);
        Vertex vertexC = vertexAt(pointC);
        Edge edgeAB = edgeBetween(pointA, pointB);
        Edge edgeFA = edgeBetween(pointF, pointA);
        Edge edgeBC = edgeBetween(pointB, pointC);
        Edge edgeCD = edgeBetween(pointC, pointD);
        Edge edgeCJ = edgeBetween(pointC, pointJ);
        GameBoard board = boardWithVerticesAndEdges(
                Set.of(vertexA, vertexAt(pointB), vertexC, vertexAt(pointD), vertexAt(pointE), vertexAt(pointF),
                        vertexAt(pointG), vertexAt(pointH), vertexAt(pointI), vertexAt(pointJ)),
                Set.of(edgeAB, edgeBC, edgeCD, edgeBetween(pointD, pointE), edgeBetween(pointE, pointF), edgeFA,
                        edgeBetween(pointD, pointG), edgeBetween(pointG, pointH),
                        edgeBetween(pointH, pointI), edgeBetween(pointI, pointJ), edgeCJ));

        Set<Edge> incidentEdgesAtA = board.getIncidentEdges(vertexA);
        assertEquals(Set.of(edgeAB, edgeFA), incidentEdgesAtA);
        assertEquals(Set.of(edgeBC, edgeCD, edgeCJ), board.getIncidentEdges(vertexC));
        assertThrows(UnsupportedOperationException.class, incidentEdgesAtA::clear);
    }

    @Test
    void Constructor_OnTwoRings_GetAdjacentEdgesReturnsEdgesSharingEitherEndpoint() {
        Edge edgeAB = edgeBetween(pointA, pointB);
        Edge edgeBC = edgeBetween(pointB, pointC);
        Edge edgeCD = edgeBetween(pointC, pointD);
        Edge edgeDE = edgeBetween(pointD, pointE);
        Edge edgeFA = edgeBetween(pointF, pointA);
        Edge edgeDG = edgeBetween(pointD, pointG);
        Edge edgeCJ = edgeBetween(pointC, pointJ);
        GameBoard board = boardWithVerticesAndEdges(
                Set.of(vertexAt(pointA), vertexAt(pointB), vertexAt(pointC), vertexAt(pointD), vertexAt(pointE),
                        vertexAt(pointF), vertexAt(pointG), vertexAt(pointH), vertexAt(pointI), vertexAt(pointJ)),
                Set.of(edgeAB, edgeBC, edgeCD, edgeDE, edgeBetween(pointE, pointF), edgeFA,
                        edgeDG, edgeBetween(pointG, pointH), edgeBetween(pointH, pointI), edgeBetween(pointI, pointJ), edgeCJ));

        assertEquals(Set.of(edgeFA, edgeBC), board.getAdjacentEdges(edgeAB));
        assertEquals(Set.of(edgeAB, edgeCD, edgeCJ), board.getAdjacentEdges(edgeBC));
        assertEquals(Set.of(edgeBC, edgeCJ, edgeDE, edgeDG), board.getAdjacentEdges(edgeCD));
    }

    // produceResourcesForToken tests

    @Test
    void ProduceResourcesForToken_OnBoardWithoutHexes_DoesNothing() {
        GameBoard board = boardWithHexes();

        assertDoesNotThrow(() -> board.produceResourcesForToken(6));
    }

    @Test
    void ProduceResourcesForToken_OnBoardWithOneMatchingHex_AsksThatHexToProduce() {
        Hex hex = hexExpectedToProduce(8);
        GameBoard board = boardWithHexes(hex);

        board.produceResourcesForToken(8);

        EasyMock.verify(hex);
    }

    @Test
    void ProduceResourcesForToken_WhenNoHexMatches_NoHexProduces() {
        Hex first = hexNotExpectedToProduce(3);
        Hex second = hexNotExpectedToProduce(4);
        Hex third = hexNotExpectedToProduce(9);
        GameBoard board = boardWithHexes(first, second, third);

        board.produceResourcesForToken(6);

        EasyMock.verify(first, second, third);
    }

    @Test
    void ProduceResourcesForToken_WhenOnlyFirstHexMatches_OnlyFirstHexProduces() {
        Hex first = hexExpectedToProduce(2);
        Hex second = hexNotExpectedToProduce(5);
        Hex third = hexNotExpectedToProduce(9);
        GameBoard board = boardWithHexes(first, second, third);

        board.produceResourcesForToken(2);

        EasyMock.verify(first, second, third);
    }

    @Test
    void ProduceResourcesForToken_WhenOnlyLastHexMatches_OnlyLastHexProduces() {
        Hex first = hexNotExpectedToProduce(5);
        Hex second = hexNotExpectedToProduce(9);
        Hex third = hexExpectedToProduce(12);
        GameBoard board = boardWithHexes(first, second, third);

        board.produceResourcesForToken(12);

        EasyMock.verify(first, second, third);
    }

    @Test
    void ProduceResourcesForToken_WhenOnlyMiddleHexMatches_OnlyMiddleHexProduces() {
        Hex first = hexNotExpectedToProduce(3);
        Hex second = hexExpectedToProduce(5);
        Hex third = hexNotExpectedToProduce(9);
        GameBoard board = boardWithHexes(first, second, third);

        board.produceResourcesForToken(5);

        EasyMock.verify(first, second, third);
    }

    @Test
    void ProduceResourcesForToken_WhenTwoHexesShareTheToken_BothProduce() {
        Hex firstEight = hexExpectedToProduce(8);
        Hex other = hexNotExpectedToProduce(3);
        Hex secondEight = hexExpectedToProduce(8);
        GameBoard board = boardWithHexes(firstEight, other, secondEight);

        board.produceResourcesForToken(8);

        EasyMock.verify(firstEight, other, secondEight);
    }

    @Test
    void ProduceResourcesForToken_BelowMinimumTokenValue_ThrowsIllegalArgumentException() {
        Hex first = hexNotExpectedToProduce(3);
        Hex second = hexNotExpectedToProduce(4);
        GameBoard board = boardWithHexes(first, second);

        assertThrows(IllegalArgumentException.class, () -> board.produceResourcesForToken(1));
    }

    @Test
    void ProduceResourcesForToken_AboveMaximumTokenValue_ThrowsIllegalArgumentException() {
        Hex first = hexNotExpectedToProduce(3);
        Hex second = hexNotExpectedToProduce(4);
        GameBoard board = boardWithHexes(first, second);

        assertThrows(IllegalArgumentException.class, () -> board.produceResourcesForToken(13));
    }

    @Test
    void ProduceResourcesForToken_WithRobberValueSeven_NoHexProduces() {
        Hex first = hexNotExpectedToProduce(6);
        Hex second = hexNotExpectedToProduce(8);
        GameBoard board = boardWithHexes(first, second);

        board.produceResourcesForToken(7);

        EasyMock.verify(first, second);
    }

    @Test
    void ProduceResourcesForToken_OnFullBoardWithTwoHexesOfTokenEight_ExactlyThoseProduce() {
        List<Hex> hexes = fullBoardHexes();
        GameBoard board = boardWithHexes(hexes.toArray(new Hex[0]));

        board.produceResourcesForToken(ROLLED_TOKEN);

        EasyMock.verify(hexes.toArray());
    }

    // addPieceAtLocation tests

    @Test
    void AddPieceAtLocation_SettlementOnEmptyVertex_VertexAddsPieceAndObserversNotified() {
        Settlement settlement = EasyMock.createMock(Settlement.class);
        Vertex vertex = EasyMock.createMock(Vertex.class);
        vertex.addPiece(settlement);
        EasyMock.expectLastCall();
        Observer observer = observerExpectingOneUpdate();
        EasyMock.replay(settlement, vertex);
        GameBoard board = boardWithHexes();

        board.addObserver(observer);

        board.addPieceAtLocation(settlement, vertex);

        EasyMock.verify(vertex, observer);
    }

    @Test
    void AddPieceAtLocation_CityOnEmptyVertex_VertexAddsIt() {
        City city = EasyMock.createMock(City.class);
        Vertex vertex = EasyMock.createMock(Vertex.class);
        assertLocationIsToldToAdd(city, vertex);
    }

    @Test
    void AddPieceAtLocation_RoadOnEmptyEdge_EdgeAddsIt() {
        Road road = EasyMock.createMock(Road.class);
        Edge edge = EasyMock.createMock(Edge.class);
        assertLocationIsToldToAdd(road, edge);
    }

    @Test
    void AddPieceAtLocation_HarborOnEmptyEdge_EdgeAddsIt() {
        Harbor harbor = EasyMock.createMock(Harbor.class);
        Edge edge = EasyMock.createMock(Edge.class);
        assertLocationIsToldToAdd(harbor, edge);
    }

    @Test
    void AddPieceAtLocation_RobberOnEmptyHex_HexAddsIt() {
        Robber robber = EasyMock.createMock(Robber.class);
        Hex hex = EasyMock.createMock(Hex.class);
        assertLocationIsToldToAdd(robber, hex);
    }

    @Test
    void AddPieceAtLocation_HarborOnEdgeHoldingRoad_EdgeAddsBoth() {
        Road road = EasyMock.createMock(Road.class);
        Harbor harbor = EasyMock.createMock(Harbor.class);
        Edge edge = EasyMock.createStrictMock(Edge.class); // checks both calls and their order
        edge.addPiece(road);
        edge.addPiece(harbor);
        EasyMock.replay(road, harbor, edge);
        GameBoard board = boardWithHexes();

        board.addPieceAtLocation(road, edge);
        board.addPieceAtLocation(harbor, edge);

        EasyMock.verify(edge);
    }

    // removePieceFromLocation tests

    @Test
    void RemovePieceFromLocation_OnlyPieceOnVertex_VertexRemovesItAndObserversNotified() {
        assertPieceIsRemovedAndObserversNotified(
                EasyMock.createMock(Vertex.class), SETTLEMENT_DATA);
    }

    @Test
    void RemovePieceFromLocation_OnlyRoadOnEdge_EdgeRemovesIt() {
        assertLocationIsToldToRemove(
                EasyMock.createMock(Edge.class), ROAD_DATA);
    }

    @Test
    void RemovePieceFromLocation_RobberOnHex_HexRemovesIt() {
        assertLocationIsToldToRemove(
                EasyMock.createMock(Hex.class), ROBBER_DATA);
    }

    @Test
    void RemovePieceFromLocation_OnVertexWithNoPieces_NothingIsRemoved() {
        assertNothingRemoved(
                EasyMock.createMock(Vertex.class), SETTLEMENT_DATA);
    }

    @Test
    void RemovePieceFromLocation_WhenPieceDataMatchesNone_NothingIsRemoved() {
        assertNothingRemoved(
                EasyMock.createMock(Vertex.class), ROAD_DATA);
    }

    @Test
    void RemovePieceFromLocation_RoadThenHarborOnEdge_RemovingRoadRemovesOnlyRoad() {
        Edge edge = EasyMock.createMock(Edge.class);
        EasyMock.expect(edge.holdsPieceWithData(ROAD_DATA)).andStubReturn(true);
        EasyMock.expect(edge.holdsPieceWithData(HARBOR_DATA)).andStubReturn(true);
        edge.removePieceWithData(ROAD_DATA);
        EasyMock.expectLastCall();
        EasyMock.replay(edge);

        boardWithHexes().removePieceFromLocation(ROAD_DATA, edge);

        EasyMock.verify(edge);
    }

    @Test
    void RemovePieceFromLocation_RoadThenHarborOnEdge_RemovingHarborRemovesOnlyHarbor() {
        Edge edge = EasyMock.createMock(Edge.class);
        EasyMock.expect(edge.holdsPieceWithData(ROAD_DATA)).andStubReturn(true);
        EasyMock.expect(edge.holdsPieceWithData(HARBOR_DATA)).andStubReturn(true);
        edge.removePieceWithData(HARBOR_DATA);
        EasyMock.expectLastCall();
        EasyMock.replay(edge);

        boardWithHexes().removePieceFromLocation(HARBOR_DATA, edge);

        EasyMock.verify(edge);
    }

    @Test
    void RemovePieceFromLocation_WithEqualButDistinctPieceData_VertexRemovesIt() {
        Vertex vertex = EasyMock.createMock(Vertex.class);
        EasyMock.expect(vertex.holdsPieceWithData(SETTLEMENT_DATA)).andStubReturn(true);
        vertex.removePieceWithData(SETTLEMENT_DATA);
        EasyMock.expectLastCall();
        EasyMock.replay(vertex);

        boardWithHexes().removePieceFromLocation(new PieceData(Color.RED, PieceType.SETTLEMENT), vertex);

        EasyMock.verify(vertex);
    }

    // createNeighbors() tests

    @Test
    void CreateNeighbors_WithNoVerticesOrEdges_DoesNotThrow() {
        assertDoesNotThrow(() -> boardWithVerticesAndEdges(Set.of(), Set.of()));
    }

    @Test
    void CreateNeighbors_OnSingleHexRing_EachVertexHasItsTwoNeighbors() {
        Vertex vertexA = vertexAt(pointA);
        Vertex vertexB = vertexAt(pointB);
        Vertex vertexC = vertexAt(pointC);
        Vertex vertexD = vertexAt(pointD);
        Vertex vertexE = vertexAt(pointE);
        Vertex vertexF = vertexAt(pointF);
        GameBoard board = boardWithVerticesAndEdges(
                orderedSetOf(vertexA, vertexB, vertexC, vertexD, vertexE, vertexF),
                orderedSetOf(edgeBetween(pointA, pointB), edgeBetween(pointB, pointC), edgeBetween(pointC, pointD),
                        edgeBetween(pointD, pointE), edgeBetween(pointE, pointF), edgeBetween(pointF, pointA)));

        assertEquals(Set.of(vertexB, vertexF), board.getAdjacentVertices(vertexA));
        assertEquals(Set.of(vertexE, vertexA), board.getAdjacentVertices(vertexF));
    }

    @Test
    void CreateNeighbors_OnTwoHexesSharingAnEdge_SharedVerticesMergeNeighbors() {
        Vertex vertexA = vertexAt(pointA);
        Vertex vertexB = vertexAt(pointB);
        Vertex vertexC = vertexAt(pointC);
        Vertex vertexD = vertexAt(pointD);
        Vertex vertexE = vertexAt(pointE);
        Vertex vertexF = vertexAt(pointF);
        Vertex vertexG = vertexAt(pointG);
        Vertex vertexH = vertexAt(pointH);
        Vertex vertexI = vertexAt(pointI);
        Vertex vertexJ = vertexAt(pointJ);
        GameBoard board = boardWithVerticesAndEdges(
                orderedSetOf(vertexA, vertexB, vertexC, vertexD, vertexE, vertexF, vertexG, vertexH, vertexI, vertexJ),
                orderedSetOf(edgeBetween(pointA, pointB), edgeBetween(pointB, pointC), edgeBetween(pointC, pointD),
                        edgeBetween(pointD, pointE), edgeBetween(pointE, pointF), edgeBetween(pointF, pointA),
                        edgeBetween(pointD, pointG), edgeBetween(pointG, pointH), edgeBetween(pointH, pointI),
                        edgeBetween(pointI, pointJ), edgeBetween(pointJ, pointC)));

        assertEquals(Set.of(vertexB, vertexD, vertexJ), board.getAdjacentVertices(vertexC));
        assertEquals(Set.of(vertexC, vertexE, vertexG), board.getAdjacentVertices(vertexD));
    }

    @Test
    void CreateNeighbors_OnStandardLandBoard_ThirtySixVerticesHaveThreeNeighborsAndEighteenTwo() {
        java.util.Map<Point, Vertex> vertices = new java.util.LinkedHashMap<>();
        Set<Edge> edges = new LinkedHashSet<>();

        for (Set<Point> endpoints : landEndpointPairs()) {
            for (Point point : endpoints) {
                vertices.computeIfAbsent(point, GameBoardTests::vertexAt);
            }
            edges.add(edgeJoining(endpoints));
        }

        assertEquals(54, vertices.size());
        assertEquals(72, edges.size());

        GameBoard board = boardWithVerticesAndEdges(new LinkedHashSet<>(vertices.values()), edges);

        assertEquals(36, cornersWithNeighborCount(board, vertices.values(), 3));
        assertEquals(18, cornersWithNeighborCount(board, vertices.values(), 2));
    }

}
