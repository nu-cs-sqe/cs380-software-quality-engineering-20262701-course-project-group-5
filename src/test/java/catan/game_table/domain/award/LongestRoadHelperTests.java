package catan.game_table.domain.award;

import catan.game_table.domain.Color;
import catan.game_table.domain.GamePlayersHolder;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.board.Edge;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.board.Vertex;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.PieceType;
import catan.game_table.domain.player.GamePlayer;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import java.util.*;

import static catan.game_table.domain.board.BoardMockUtil.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class LongestRoadHelperTests {

    @Test
    public void UpdateLongestRoad_GivenNoExistingLongestRoad_AndNewRoadMakesLength4_ExpectNothingChanges() {

        Color playerColor1 = Color.RED;
        Color playerColor2 = Color.BLUE;

        List<Piece> player1Roads = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            player1Roads.add(makePieceMock(PieceType.ROAD, playerColor1));
        }

        List<Piece> player2Roads = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            player2Roads.add(makePieceMock(PieceType.ROAD, playerColor2));
        }

        Piece player1NewRoad = makePieceMock(PieceType.ROAD, playerColor1);

        Set<String> vertexNames = Set.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K");
        Map<String, List<Piece>> vertexPieces = Map.of();
        Map<String, Vertex> vertexMap = makeVertexMocks(vertexNames, vertexPieces);

        Set<Set<String>> edgeNamePairs = Set.of(
                Set.of("A", "B"),
                Set.of("B", "C"),
                Set.of("C", "D"),
                Set.of("D", "E"),
                Set.of("E", "F"),
                Set.of("F", "G"),
                Set.of("G", "H"),
                Set.of("H", "I"),
                Set.of("I", "J"),
                Set.of("J", "K")
        );
        Map<Set<String>, List<Piece>> edgePieces = new HashMap<>(Map.of(
                Set.of("A", "B"), List.of(player1Roads.get(0)),
                Set.of("B", "C"), List.of(player1Roads.get(1)),
                Set.of("C", "D"), List.of(player1Roads.get(2)),
                Set.of("D", "E"), List.of(player1Roads.get(3)),
                Set.of("E", "F"), List.of(player2Roads.get(0)),
                Set.of("F", "G"), List.of(player2Roads.get(1)),
                Set.of("G", "H"), List.of(player2Roads.get(2)),
                Set.of("H", "I"), List.of(player2Roads.get(3)),
                Set.of("I", "J"), List.of(player1NewRoad)
        ));
        Map<Set<String>, Edge> edgeMap = makeEdgeMocks(edgeNamePairs, edgePieces);

        GameBoard gameBoard = makeGameBoardMock(vertexMap, edgeMap);

        GamePlayersHolder gamePlayersHolder = EasyMock.createMock(GameSession.class);

        GamePlayer player1 = EasyMock.createNiceMock(GamePlayer.class);
        GamePlayer player2 = EasyMock.createNiceMock(GamePlayer.class);

        EasyMock.expect(gamePlayersHolder.getPlayers()).andStubReturn(Map.of(playerColor1, player1, playerColor2, player2));
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player1);
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player2);

        EasyMock.expect(player1.getAwards()).andStubReturn(new ArrayList<>());
        EasyMock.expect(player2.getAwards()).andStubReturn(new ArrayList<>());

        player1.addAward(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected call")).anyTimes();
        player2.addAward(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected call")).anyTimes();

        EasyMock.replay(gamePlayersHolder, player1, player2);

        LongestRoadHelper longestRoadHelper = new LongestRoadHelper(gameBoard, gamePlayersHolder);
        longestRoadHelper.updateLongestRoad();

        EasyMock.verify(player1, player2);

    }

    @Test
    public void UpdateLongestRoad_GivenNoExistingLongestRoad_AndNewRoadMakesLength5_ExpectAwardGiven() {

        Color playerColor1 = Color.RED;
        Color playerColor2 = Color.BLUE;

        List<Piece> player1Roads = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            player1Roads.add(makePieceMock(PieceType.ROAD, playerColor1));
        }

        List<Piece> player2Roads = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            player2Roads.add(makePieceMock(PieceType.ROAD, playerColor2));
        }

        Piece player2NewRoad = makePieceMock(PieceType.ROAD, playerColor2);

        Set<String> vertexNames = Set.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K");
        Map<String, List<Piece>> vertexPieces = Map.of();
        Map<String, Vertex> vertexMap = makeVertexMocks(vertexNames, vertexPieces);

        Set<Set<String>> edgeNamePairs = Set.of(
                Set.of("A", "B"),
                Set.of("B", "C"),
                Set.of("C", "D"),
                Set.of("D", "E"),
                Set.of("E", "F"),
                Set.of("F", "G"),
                Set.of("G", "H"),
                Set.of("H", "I"),
                Set.of("I", "J"),
                Set.of("J", "K")
        );
        Map<Set<String>, List<Piece>> edgePieces = new HashMap<>(Map.of(
                Set.of("A", "B"), List.of(player1Roads.get(0)),
                Set.of("B", "C"), List.of(player1Roads.get(1)),
                Set.of("C", "D"), List.of(player1Roads.get(2)),
                Set.of("D", "E"), List.of(player1Roads.get(3)),
                Set.of("E", "F"), List.of(player2Roads.get(0)),
                Set.of("F", "G"), List.of(player2Roads.get(1)),
                Set.of("G", "H"), List.of(player2Roads.get(2)),
                Set.of("H", "I"), List.of(player2Roads.get(3)),
                Set.of("I", "J"), List.of(player2NewRoad)
        ));
        Map<Set<String>, Edge> edgeMap = makeEdgeMocks(edgeNamePairs, edgePieces);

        GameBoard gameBoard = makeGameBoardMock(vertexMap, edgeMap);

        GamePlayersHolder gamePlayersHolder = EasyMock.createMock(GameSession.class);

        GamePlayer player1 = EasyMock.createNiceMock(GamePlayer.class);
        GamePlayer player2 = EasyMock.createNiceMock(GamePlayer.class);

        EasyMock.expect(gamePlayersHolder.getPlayers()).andStubReturn(Map.of(playerColor1, player1, playerColor2, player2));
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player1);
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player2);

        EasyMock.expect(player1.getAwards()).andStubReturn(new ArrayList<>());
        EasyMock.expect(player2.getAwards()).andStubReturn(new ArrayList<>());

        player1.addAward(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected call")).anyTimes();
        player2.addAward(EasyMock.anyObject());
        List<Object> actualArgs = new ArrayList<>();
        EasyMock.expectLastCall().andAnswer(() -> {
            actualArgs.addAll(Arrays.asList(EasyMock.getCurrentArguments()));
            return null;
        });

        EasyMock.replay(gamePlayersHolder, player1, player2);

        LongestRoadHelper longestRoadHelper = new LongestRoadHelper(gameBoard, gamePlayersHolder);
        longestRoadHelper.updateLongestRoad();

        EasyMock.verify(player1, player2);
        assertInstanceOf(LongestRoadAward.class, actualArgs.getFirst());

    }

    @Test
    public void UpdateLongestRoad_GivenExistingLongestRoadOfLength5_AndNewRoadMakesLength5_ExpectNoChange() {

        Color playerColor1 = Color.RED;
        Color playerColor2 = Color.BLUE;

        List<Piece> player1Roads = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            player1Roads.add(makePieceMock(PieceType.ROAD, playerColor1));
        }

        List<Piece> player2Roads = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            player2Roads.add(makePieceMock(PieceType.ROAD, playerColor2));
        }

        Piece player2NewRoad = makePieceMock(PieceType.ROAD, playerColor2);

        Set<String> vertexNames = Set.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K");
        Map<String, List<Piece>> vertexPieces = Map.of();
        Map<String, Vertex> vertexMap = makeVertexMocks(vertexNames, vertexPieces);

        Set<Set<String>> edgeNamePairs = Set.of(
                Set.of("A", "B"),
                Set.of("B", "C"),
                Set.of("C", "D"),
                Set.of("D", "E"),
                Set.of("E", "F"),
                Set.of("F", "G"),
                Set.of("G", "H"),
                Set.of("H", "I"),
                Set.of("I", "J"),
                Set.of("J", "K")
        );
        Map<Set<String>, List<Piece>> edgePieces = new HashMap<>(Map.of(
                Set.of("A", "B"), List.of(player1Roads.get(0)),
                Set.of("B", "C"), List.of(player1Roads.get(1)),
                Set.of("C", "D"), List.of(player1Roads.get(2)),
                Set.of("D", "E"), List.of(player1Roads.get(3)),
                Set.of("E", "F"), List.of(player1Roads.get(4)),
                Set.of("F", "G"), List.of(player2Roads.get(0)),
                Set.of("G", "H"), List.of(player2Roads.get(1)),
                Set.of("H", "I"), List.of(player2Roads.get(2)),
                Set.of("I", "J"), List.of(player2Roads.get(3)),
                Set.of("J", "K"), List.of(player2NewRoad)
        ));
        Map<Set<String>, Edge> edgeMap = makeEdgeMocks(edgeNamePairs, edgePieces);

        GameBoard gameBoard = makeGameBoardMock(vertexMap, edgeMap);

        GamePlayersHolder gamePlayersHolder = EasyMock.createMock(GameSession.class);

        GamePlayer player1 = EasyMock.createNiceMock(GamePlayer.class);
        GamePlayer player2 = EasyMock.createNiceMock(GamePlayer.class);

        EasyMock.expect(gamePlayersHolder.getPlayers()).andStubReturn(Map.of(playerColor1, player1, playerColor2, player2));
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player1);
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player2);

        EasyMock.expect(player1.getAwards()).andStubReturn(new ArrayList<>());
        EasyMock.expect(player2.getAwards()).andStubReturn(new ArrayList<>());

        player1.addAward(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected call")).anyTimes();
        player2.addAward(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected call")).anyTimes();

        EasyMock.replay(gamePlayersHolder, player1, player2);

        LongestRoadHelper longestRoadHelper = new LongestRoadHelper(gameBoard, gamePlayersHolder);
        longestRoadHelper.updateLongestRoad();

        EasyMock.verify(player1, player2);

    }

    @Test
    public void UpdateLongestRoad_GivenExistingLongestRoadOfLength5_AndNewRoadMakesLength6_ExpectAwardGiven() {

        Color playerColor1 = Color.RED;
        Color playerColor2 = Color.BLUE;

        List<Piece> player1Roads = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            player1Roads.add(makePieceMock(PieceType.ROAD, playerColor1));
        }

        Piece player1NewRoad = makePieceMock(PieceType.ROAD, playerColor2);

        Set<String> vertexNames = Set.of("A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K");
        Map<String, List<Piece>> vertexPieces = Map.of();
        Map<String, Vertex> vertexMap = makeVertexMocks(vertexNames, vertexPieces);

        Set<Set<String>> edgeNamePairs = Set.of(
                Set.of("A", "B"),
                Set.of("B", "C"),
                Set.of("C", "D"),
                Set.of("D", "E"),
                Set.of("E", "F"),
                Set.of("F", "G"),
                Set.of("G", "H"),
                Set.of("H", "I"),
                Set.of("I", "J"),
                Set.of("J", "K")
        );
        Map<Set<String>, List<Piece>> edgePieces = new HashMap<>(Map.of(
                Set.of("A", "B"), List.of(player1Roads.get(0)),
                Set.of("B", "C"), List.of(player1Roads.get(1)),
                Set.of("C", "D"), List.of(player1Roads.get(2)),
                Set.of("D", "E"), List.of(player1Roads.get(3)),
                Set.of("E", "F"), List.of(player1Roads.get(4)),
                Set.of("F", "G"), List.of(player1NewRoad)
        ));
        Map<Set<String>, Edge> edgeMap = makeEdgeMocks(edgeNamePairs, edgePieces);

        GameBoard gameBoard = makeGameBoardMock(vertexMap, edgeMap);

        GamePlayersHolder gamePlayersHolder = EasyMock.createMock(GameSession.class);

        GamePlayer player1 = EasyMock.createNiceMock(GamePlayer.class);
        GamePlayer player2 = EasyMock.createNiceMock(GamePlayer.class);

        EasyMock.expect(gamePlayersHolder.getPlayers()).andStubReturn(Map.of(playerColor1, player1, playerColor2, player2));
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player1);
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player2);

        EasyMock.expect(player1.getAwards()).andStubReturn(new ArrayList<>());
        EasyMock.expect(player2.getAwards()).andStubReturn(new ArrayList<>());

        player1.addAward(EasyMock.anyObject());
        List<Object> actualArgs = new ArrayList<>();
        EasyMock.expectLastCall().andAnswer(() -> {
            actualArgs.addAll(Arrays.asList(EasyMock.getCurrentArguments()));
            return null;
        });
        player2.addAward(EasyMock.anyObject());
        EasyMock.expectLastCall().andThrow(new AssertionFailedError("Unexpected call")).anyTimes();

        EasyMock.replay(gamePlayersHolder, player1, player2);

        LongestRoadHelper longestRoadHelper = new LongestRoadHelper(gameBoard, gamePlayersHolder);
        longestRoadHelper.updateLongestRoad();

        EasyMock.verify(player1, player2);
        assertInstanceOf(LongestRoadAward.class, actualArgs.getFirst());

    }

    @Test
    public void LongestRoadChanged_GivenNoUpdateYet_ExpectFalse() {

        Color playerColor1 = Color.RED;
        Color playerColor2 = Color.BLUE;

        GamePlayer player1 = EasyMock.createNiceMock(GamePlayer.class);
        GamePlayer player2 = EasyMock.createNiceMock(GamePlayer.class);
        GameBoard gameBoard = EasyMock.createMock(GameBoard.class);
        GamePlayersHolder gamePlayersHolder = EasyMock.createMock(GameSession.class);

        EasyMock.expect(gamePlayersHolder.getPlayers()).andStubReturn(Map.of(playerColor1, player1, playerColor2, player2));
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player1);
        EasyMock.expect(gamePlayersHolder.getPlayerWithColor(playerColor1)).andStubReturn(player2);

        EasyMock.replay(gameBoard, gamePlayersHolder, player1, player2);

        LongestRoadHelper longestRoadHelper = new LongestRoadHelper(gameBoard, gamePlayersHolder);

        boolean changed = longestRoadHelper.longestRoadChanged();

        assertFalse(changed);

    }

}
