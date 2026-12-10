package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.ui.views.LobbyView;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.*;

public class LobbyControllerTests {

    @Test
    public void start_LobbyViewIsShown() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        lobbyView.show();
        EasyMock.expectLastCall();

        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        lobbyController.start();

        EasyMock.verify(lobbyView);
    }

    // onPlayerStart() tests
    @Test
    public void validatePlayerCount_3Players_NoLoop_Return3() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        String playerNum = "3";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(playerNum);

        EasyMock.replay(lobbyView, startMatch);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        assertEquals(Integer.parseInt(playerNum), lobbyController.validatePlayerCount());

        EasyMock.verify(lobbyView, startMatch);
    }

    // onPlayerStart() tests
    @Test
    public void validatePlayerCount_4Players_NoLoop_Return4() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        String playerNum = "4";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(playerNum);

        EasyMock.replay(lobbyView, startMatch);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        assertEquals(Integer.parseInt(playerNum), lobbyController.validatePlayerCount());

        EasyMock.verify(lobbyView, startMatch);
    }

    @Test
    public void validatePlayerCount_Enter2_ShowErrorReLoop_Enter3_Return3() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        String invalidPlayerNum = "2";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(invalidPlayerNum);
        lobbyView.showError(INVALID_PLAYER_NUM_MESSAGE);
        EasyMock.expectLastCall();
        String playerNum = "3";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(playerNum);

        EasyMock.replay(lobbyView, startMatch);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        assertEquals(Integer.parseInt(playerNum), lobbyController.validatePlayerCount());

        EasyMock.verify(lobbyView, startMatch);
    }

    @Test
    public void validatePlayerCount_EnterLetter_CatchAndShowErrorsReLoop_Enter4_Return4() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        String invalidPlayerNum = "f";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(invalidPlayerNum);
        NumberFormatException inputException = new NumberFormatException("For input string: \"f\"");
        lobbyView.showError(inputException.getMessage());
        lobbyView.showError(INVALID_PLAYER_NUM_MESSAGE);
        EasyMock.expectLastCall();
        String playerNum = "4";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(playerNum);

        EasyMock.replay(lobbyView, startMatch);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        assertEquals(Integer.parseInt(playerNum), lobbyController.validatePlayerCount());

        EasyMock.verify(lobbyView, startMatch);
    }

    // validatePlayerNames() tests
    @Test
    public void validatePlayerNames_InputColorsRedBlue_Input2ValidNames_ReturnsListOf2Names() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();
        String playerNum = "4";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(playerNum);

        EasyMock.replay(lobbyView, startMatch);

        List<Color> colorList = List.of(Color.RED, Color.BLUE);

        String firstPlayerName = "Hayley";
        EasyMock.expect(lobbyView.chooseName(colorList.get(0))).andReturn(firstPlayerName);
        String secondPlayerName = "Xavier";
        EasyMock.expect(lobbyView.chooseName(colorList.get(1))).andReturn(secondPlayerName);

        EasyMock.replay(lobbyView, startMatch);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);
        List<String> namesList = List.of(firstPlayerName, secondPlayerName);
        assertEquals(namesList, lobbyController.validatePlayerNames(colorList));

        EasyMock.verify(lobbyView, startMatch);
    }

    @Test
    public void validatePlayerNames_InputColorsRedBlue_Input1ValidName1Invalid_ErrorAndLoop_ReturnListOf2Names() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        Consumer<List<PlayerData>> startMatch = EasyMock.createMock(Consumer.class);

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        List<Color> colorList = List.of(Color.RED, Color.BLUE);

        String firstPlayerNameInvalid = "";
        EasyMock.expect(lobbyView.chooseName(colorList.getFirst())).andReturn(firstPlayerNameInvalid);
        lobbyView.showError(INVALID_NAME_MESSAGE);
        EasyMock.expectLastCall();
        String firstPlayerName = "Hayley";
        EasyMock.expect(lobbyView.chooseName(colorList.getFirst())).andReturn(firstPlayerName);
        String secondPlayerName = "Xavier";
        EasyMock.expect(lobbyView.chooseName(colorList.get(1))).andReturn(secondPlayerName);

        EasyMock.replay(lobbyView, startMatch);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);
        List<String> namesList = List.of(firstPlayerName, secondPlayerName);
        assertEquals(namesList, lobbyController.validatePlayerNames(colorList));

        EasyMock.verify(lobbyView, startMatch);
    }

    // onPlayerStart() tests
    @Test
    public void onPlayerStart_3ValidPlayersInfo_ReturnsListOf3PlayerData_Callback() {
        LobbyView lobbyView = EasyMock.createMock(LobbyView.class);
        List<PlayerData> receivedPlayers = new ArrayList<>();
        Consumer<List<PlayerData>> startMatch = receivedPlayers::addAll;

        lobbyView.setOnStart(EasyMock.anyObject(Runnable.class));
        EasyMock.expectLastCall();

        String playerNum = "3";
        EasyMock.expect(lobbyView.choosePlayerCount()).andReturn(playerNum);

        List<Color> colorList = List.of(Color.BLUE, Color.RED, Color.ORANGE);
        EasyMock.expect(lobbyView.getColorList(Integer.parseInt(playerNum))).andReturn(colorList);

        EasyMock.expect(lobbyView.chooseName(colorList.getFirst())).andReturn("Anthony");
        EasyMock.expect(lobbyView.chooseName(colorList.get(1))).andReturn("Breanna");
        EasyMock.expect(lobbyView.chooseName(colorList.get(2))).andReturn("Daniel");

        EasyMock.replay(lobbyView);

        LobbyController lobbyController = new LobbyController(lobbyView, startMatch);

        lobbyController.onPlayerStart();

        EasyMock.verify(lobbyView);
        assertEquals(
                List.of(new PlayerData(Color.BLUE, "Anthony"),
                        new PlayerData(Color.RED, "Breanna"),
                        new PlayerData(Color.ORANGE, "Daniel")),
                receivedPlayers);
    }

    private static final String INVALID_PLAYER_NUM_MESSAGE = "Invalid entry, please enter 3 or 4.";
    private static final String INVALID_NAME_MESSAGE = "Please enter at least 1 character";
}
