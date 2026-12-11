package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.Dice;
import catan.game_table.domain.GamePhase;
import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.events.*;
import catan.game_table.domain.GameSession;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.ui.views.GameTableView;
import javafx.util.Pair;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class GameTableControllerTests {
    @Test
    public void updateWithoutEvent_ViewIsShown() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);
        Color playerColor = Color.BLUE;
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(playerColor);
        GamePlayer gamePlayer = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gamePlayer);
        PlayerData playerData = new PlayerData(playerColor, "Hayley");
        EasyMock.expect(gamePlayer.getPlayerData()).andReturn(playerData);
        gameTableView.show(playerData);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder, gamePlayer);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.updateWithoutEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, gamePlayer);
    }

    // canHandleEventType(Event event) tests
    @Test
    public void canHandleEventType_FreePlayEventForBluePlayer_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);
        FreePlayEvent event = new FreePlayEvent(Color.BLUE);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_PlacementEvent_False() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);
        PlacementEvent event = new PlacementEvent();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertFalse(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_DiceRollEvent_BluePlayer_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);
        DiceRollEvent event = new DiceRollEvent(Color.BLUE);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void canHandleEventType_ProductionEvent_RolledFive_True() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);
        int tokenRolled = 5;
        ProductionEvent event = new ProductionEvent(tokenRolled);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        assertTrue(gameTableController.canHandleEventType(event));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    // startHandlingEvent()
    @Test
    public void startHandlingEvent_FreePlayEventForBlue_ShowsTableDisplayActionsOptions() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;

        FreePlayEvent freePlayEvent = new FreePlayEvent(playerColor);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(playerColor);
        GamePlayer gamePlayer = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gamePlayer);
        PlayerData playerData = new PlayerData(playerColor, "Hayley");
        EasyMock.expect(gamePlayer.getPlayerData()).andReturn(playerData);
        gameTableView.show(playerData);
        EasyMock.expectLastCall();

        GamePhase gamePhase = GamePhase.REGULAR;
        EasyMock.expect(gameSession.getGamePhase()).andReturn(gamePhase);
        gameTableView.displayActionOptions(gamePhase);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder, gamePlayer);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, freePlayEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, gamePlayer);
    }

    @Test
    public void startHandlingEvent_DiceRollEventForBlue_ShowTable() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        DiceRollEvent diceRollEvent = new DiceRollEvent(playerColor);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(playerColor);
        GamePlayer gamePlayer = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gamePlayer);
        PlayerData playerData = new PlayerData(playerColor, "Hayley");
        EasyMock.expect(gamePlayer.getPlayerData()).andReturn(playerData);
        gameTableView.show(playerData);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder, gamePlayer);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, diceRollEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, gamePlayer);
    }

    @Test
    public void startHandlingEvent_ProductionEventForRollSix_ShowTable() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;

        int rolledNum = 6;
        ProductionEvent productionEvent = new ProductionEvent(rolledNum);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(playerColor);
        GamePlayer gamePlayer = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gamePlayer);
        PlayerData playerData = new PlayerData(playerColor, "Hayley");
        EasyMock.expect(gamePlayer.getPlayerData()).andReturn(playerData);
        gameTableView.show(playerData);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder, gamePlayer);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, productionEvent);

        gameTableController.startHandlingEvent();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, gamePlayer);
    }

    @Test
    public void startHandlingEvent_WinEvent_ExpectIllegalStateException() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        WinCheckEvent winCheckEvent = new WinCheckEvent();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, winCheckEvent);

        assertThrows(IllegalStateException.class, gameTableController::startHandlingEvent);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    // handleTradeSelect()
    @Test
    public void handleTradeSelect_BlueOpensTrade_QueueInitiateTradeAndFree_FinishFree() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        List<Object> queuedEvents = new ArrayList<>();

        FreePlayEvent freePlayEvent = new FreePlayEvent(playerColor);
        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        expectFreePlayUpdate(gameTableView, gameSession, freePlayEvent, player);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            queuedEvents.add(EasyMock.getCurrentArguments()[0]);
            return null;
        }).times(2);


        EasyMock.replay(gameTableView);
        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);
        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, player);


        gameTableController.update();
        gameTableController.handleTradeSelect();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, player);

        assertInstanceOf(InitiateTradeEvent.class, queuedEvents.get(0));
        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(1));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    // handleDevSelect()
    @Test
    public void handleDevSelect_BluePlaysMonopoly_QueueDevAndFree_FinishFree() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        DevelopmentType devCardType = DevelopmentType.MONOPOLY;
        List<Object> queuedEvents = new ArrayList<>();

        FreePlayEvent freePlayEvent = new FreePlayEvent(playerColor);
        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        expectFreePlayUpdate(gameTableView, gameSession, freePlayEvent, player);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
                    queuedEvents.add(EasyMock.getCurrentArguments()[0]);
                    return null;
                }).times(2);

        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);
        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, player);


        gameTableController.update();
        gameTableController.handleDevSelect(devCardType);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, player);

        assertInstanceOf(DevelopmentPlayEvent.class, queuedEvents.get(0));
        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(1));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    // handlePurchaseSelect()
    @Test
    public void handlePurchaseSelect_BlueStartsPurchase_QueuePurchaseAndFree_FinishFree() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        List<Object> queuedEvents = new ArrayList<>();
        FreePlayEvent freePlayEvent = new FreePlayEvent(playerColor);
        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        expectFreePlayUpdate(gameTableView, gameSession, freePlayEvent, player);

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            queuedEvents.add(EasyMock.getCurrentArguments()[0]);
            return null;
        }).times(2);

        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, player);


        gameTableController.update();
        gameTableController.handlePurchaseSelect();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, player);

        assertInstanceOf(PurchaseEvent.class, queuedEvents.get(0));
        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(1));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    // handleDiceRoll()
    @Test
    public void handleDiceRoll_BlueRolls7_FinishDiceRoll() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        DiceRollEvent diceRollEvent = new DiceRollEvent(playerColor);
        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        List<Object> queuedEvents = new ArrayList<>();
        expectRollOrProdUpdate(gameTableView, gameSession, diceRollEvent, player);

        Dice dice = EasyMock.createMock(Dice.class);
        EasyMock.expect(gameTableHolder.getDice()).andStubReturn(dice);
        int rolledNum = 7;
        EasyMock.expect(dice.roll()).andStubReturn(rolledNum);
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        gameTableView.displayDiceRoll(playerColor, rolledNum);
        EasyMock.expectLastCall();

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            queuedEvents.add(EasyMock.getCurrentArguments()[0]);
            return null;
        }).times(1);

        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);
        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, dice, player);


        gameTableController.update();
        gameTableController.handleDiceRoll();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, dice, player);

        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(0));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    @Test
    public void handleDiceRoll_BlueRolls5_QueueProductionAndFree_FinishDiceRoll() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        DiceRollEvent diceRollEvent = new DiceRollEvent(playerColor);
        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        List<Object> queuedEvents = new ArrayList<>();
        expectRollOrProdUpdate(gameTableView, gameSession, diceRollEvent, player);

        Dice dice = EasyMock.createMock(Dice.class);
        EasyMock.expect(gameTableHolder.getDice()).andStubReturn(dice);
        int rolledNum = 5;
        EasyMock.expect(dice.roll()).andStubReturn(rolledNum);
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        gameTableView.displayDiceRoll(playerColor, rolledNum);
        EasyMock.expectLastCall();

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            queuedEvents.add(EasyMock.getCurrentArguments()[0]);
            return null;
        }).times(2);


        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);
        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, dice, player);


        gameTableController.update();
        gameTableController.handleDiceRoll();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, dice, player);

        assertInstanceOf(ProductionEvent.class, queuedEvents.get(0));
        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(1));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    //handleProduction(int rolledNum)
    @Test
    public void handleProduction_BlueProd1_ProduceAndDisplay_FinishProduction() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        Color playerColor = Color.BLUE;
        int rolledNum = 1;
        ProductionEvent productionEvent = new ProductionEvent(rolledNum);
        GamePlayer player = EasyMock.createMock(GamePlayer.class);
        expectRollOrProdUpdate(gameTableView, gameSession, productionEvent, player);

        GameBoard gameBoard = EasyMock.createMock(GameBoard.class);
        EasyMock.expect(gameTableHolder.getGameBoard()).andStubReturn(gameBoard);
        gameBoard.produceResourcesForToken(rolledNum);
        EasyMock.expectLastCall();
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andStubReturn(player);
        gameTableView.refresh(player);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView);
        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);
        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, gameBoard, player);

        gameTableController.update();
        gameTableController.handleProduction();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, gameBoard, player);

        assertFalse(gameTableController.isEventBeingHandled());
    }

    // handleViewSelect()
    @Test
    public void handleViewSelect_DisplayBoard() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        GameBoard gameBoard = EasyMock.createMock(GameBoard.class);
        EasyMock.expect(gameTableHolder.getGameBoard()).andReturn(gameBoard);
        gameTableView.displayBoard(gameBoard);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.handleViewSelect();

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    // onActionSelect()
    @Test
    public void onActionSelect_Input1_Regular_GetPlayerCards_CallDisplayDevCardOptions() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        String playerInput = "1";

        Color playerColor = Color.BLUE;

        GamePlayer gamePlayer = EasyMock.createMock(GamePlayer.class);
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andReturn(playerColor);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gamePlayer);
        PlayerInventory playerInventory = EasyMock.createMock(PlayerInventory.class);
        EasyMock.expect(gamePlayer.getInventory()).andReturn(playerInventory);
        List<DevelopmentType> devCards = List.of(DevelopmentType.MONOPOLY);
        EasyMock.expect(playerInventory.getDevelopments()).andReturn(devCards);

        gameTableView.displayDevCardOptions(devCards);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder, gamePlayer, playerInventory);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, gamePlayer, playerInventory);
    }

    @Test
    public void onActionSelect_Input2_Regular_CallHandleDiceRoll() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        String playerInput = "2";

        Color playerColor = Color.BLUE;

        Dice dice = EasyMock.createMock(Dice.class);
        EasyMock.expect(gameTableHolder.getDice()).andStubReturn(dice);
        int rolledNum = 5;
        EasyMock.expect(dice.roll()).andStubReturn(rolledNum);
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        gameTableView.displayDiceRoll(playerColor, rolledNum);
        EasyMock.expectLastCall();
        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().times(2);

        EasyMock.replay(gameTableView);
        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);
        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, dice);


        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, new FreePlayEvent(playerColor));

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, dice);
    }

    @Test
    public void onActionSelect_Input3_Regular_CallHandlePurchaseSelect() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        String playerInput = "3";

        Color playerColor = Color.BLUE;

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().times(2);

        EasyMock.replay(gameTableView);
        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, new FreePlayEvent(playerColor));

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void onActionSelect_Input4_Regular_CallHandleTradeSelect() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        String playerInput = "4";

        Color playerColor = Color.BLUE;
        List<Object> queuedEvents = new ArrayList<>();

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            queuedEvents.add(EasyMock.getCurrentArguments()[0]);
            return null;
        }).times(2);


        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, new FreePlayEvent(playerColor));
        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);

        assertInstanceOf(InitiateTradeEvent.class, queuedEvents.get(0));
        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(1));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    @Test
    public void onActionSelect_Input5_Regular_CallOnViewSelect() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        String playerInput = "5";

        GameBoard gameBoard = EasyMock.createMock(GameBoard.class);
        EasyMock.expect(gameTableHolder.getGameBoard()).andReturn(gameBoard);
        gameTableView.displayBoard(gameBoard);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void onActionSelect_InputNull_Regular_Error() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        String playerInput = "";

        gameTableView.showError(INVALID_ACTION_CHOICE);
        EasyMock.expectLastCall();
        GamePhase gamePhase = GamePhase.SETUP;
        EasyMock.expect(gameSession.getGamePhase()).andReturn(gamePhase);
        gameTableView.displayActionOptions(gamePhase);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void onActionSelect_Input1_Setup_CallHandleDiceRoll() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.SETUP);
        String playerInput = "1";

        Color playerColor = Color.BLUE;

        Dice dice = EasyMock.createMock(Dice.class);
        EasyMock.expect(gameTableHolder.getDice()).andStubReturn(dice);
        int rolledNum = 5;
        EasyMock.expect(dice.roll()).andStubReturn(rolledNum);
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        gameTableView.displayDiceRoll(playerColor, rolledNum);
        EasyMock.expectLastCall();
        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().times(2);

        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, new FreePlayEvent(playerColor));

        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder, dice);

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder, dice);
    }

    @Test
    public void onActionSelect_Input2_Setup_CallOnViewSelect() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.SETUP);
        String playerInput = "2";

        GameBoard gameBoard = EasyMock.createMock(GameBoard.class);
        EasyMock.expect(gameTableHolder.getGameBoard()).andReturn(gameBoard);
        gameTableView.displayBoard(gameBoard);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);

    }

    @Test
    public void onActionSelect_InputNull_Setup_Error() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.SETUP);
        String playerInput = "";

        gameTableView.showError(INVALID_ACTION_CHOICE);
        EasyMock.expectLastCall();
        GamePhase gamePhase = GamePhase.SETUP;
        EasyMock.expect(gameSession.getGamePhase()).andReturn(gamePhase);
        gameTableView.displayActionOptions(gamePhase);
        EasyMock.expectLastCall();

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onActionSelect(playerInput);

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    // onDevTypeSelect(String selectedAction, List<DevelopmentType> devCards)
    @Test
    public void onDevTypeSelect_Select1_ListSize3_HandleCallWithIndex0() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        String playerAction = "1";
        List<DevelopmentType> devCards = List.of(DevelopmentType.MONOPOLY, DevelopmentType.VICTORY_POINT, DevelopmentType.YEAR_OF_PLENTY);

        Color playerColor = Color.BLUE;
        List<Object> queuedEvents = new ArrayList<>();

        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);

        gameSession.queueLaterEvent(EasyMock.anyObject());
        EasyMock.expectLastCall().andAnswer(() -> {
            queuedEvents.add(EasyMock.getCurrentArguments()[0]);
            return null;
        }).times(2);

        EasyMock.replay(gameTableView);

        GameTableController gameTableController = new ControllerWithActiveEvent(
                gameTableView, gameSession, gameTableHolder, new FreePlayEvent(playerColor));

        gameSession.completeCurrentEvent(gameTableController);
        EasyMock.expectLastCall();

        EasyMock.replay(gameSession, gameTableHolder);

        gameTableController.onDevTypeSelect(new Pair<>(playerAction, devCards));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);

        assertInstanceOf(DevelopmentPlayEvent.class, queuedEvents.get(0));
        assertInstanceOf(FreePlayEvent.class, queuedEvents.get(1));
        assertFalse(gameTableController.isEventBeingHandled());
    }

    @Test
    public void onDevTypeSelect_Select2_ListSize1_ShowError_RePrompt() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        String playerAction = "2";
        List<DevelopmentType> devCards = List.of(DevelopmentType.MONOPOLY);

        gameTableView.showError(INVALID_DEV_SELECT);
        gameTableView.displayDevCardOptions(devCards);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onDevTypeSelect(new Pair<>(playerAction, devCards));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    @Test
    public void onDevTypeSelect_SelectNeg1_ListSize1_ShowError_RePrompt() {
        GameTableView gameTableView = EasyMock.createMock(GameTableView.class);
        GameSession gameSession = EasyMock.createMock(GameSession.class);
        GameTableHolder gameTableHolder = EasyMock.createMock(GameTableHolder.class);
        expectConstructorCallbacks(gameTableView);

        String playerAction = "-1";
        List<DevelopmentType> devCards = List.of(DevelopmentType.MONOPOLY);

        gameTableView.showError(INVALID_DEV_SELECT);
        gameTableView.displayDevCardOptions(devCards);

        EasyMock.replay(gameTableView, gameSession, gameTableHolder);

        GameTableController gameTableController = new GameTableController(gameTableView, gameSession, gameTableHolder);

        gameTableController.onDevTypeSelect(new Pair<>(playerAction, devCards));

        EasyMock.verify(gameTableView, gameSession, gameTableHolder);
    }

    private static final String INVALID_ACTION_CHOICE = "Please input one of the displayed numbers to take an action.";
    private static final String INVALID_DEV_SELECT = "Enter a valid number.";

    private static void expectFreePlayUpdate(
            GameTableView gameTableView,
            GameSession gameSession,
            FreePlayEvent event,
            GamePlayer gameplayer) {
        Color playerColor = Color.BLUE;
        PlayerData playerData = new PlayerData(playerColor, "Hayley");

        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);
        gameSession.beginCurrentEvent(EasyMock.isA(GameTableController.class));
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gameplayer).times(2);
        EasyMock.expect(gameplayer.getPlayerData()).andReturn(playerData).times(2);

        gameTableView.show(playerData);
        EasyMock.expectLastCall().times(2);

        EasyMock.expect(gameSession.getGamePhase()).andReturn(GamePhase.REGULAR);
        gameTableView.displayActionOptions(GamePhase.REGULAR);
        EasyMock.expectLastCall();
    }

    private static void expectRollOrProdUpdate(
            GameTableView gameTableView,
            GameSession gameSession,
            Event event,
            GamePlayer gameplayer) {
        Color playerColor = Color.BLUE;
        PlayerData playerData = new PlayerData(playerColor, "Hayley");
        EasyMock.expect(gameSession.peekCurrentEvent()).andReturn(event);
        gameSession.beginCurrentEvent(EasyMock.isA(GameTableController.class));
        EasyMock.expect(gameSession.getCurrentPlayerColor()).andStubReturn(playerColor);
        EasyMock.expect(gameSession.getPlayerWithColor(playerColor)).andReturn(gameplayer).times(2);
        EasyMock.expect(gameplayer.getPlayerData()).andReturn(playerData).times(2);

        gameTableView.show(playerData);
        EasyMock.expectLastCall().times(2);
    }

    private static class ControllerWithActiveEvent extends GameTableController {
        ControllerWithActiveEvent(GameTableView view, GameSession session, GameTableHolder holder, Event event) {
            super(view, session, holder);
            handledEvent = Optional.of(event);
        }
    }

    private static void expectConstructorCallbacks(GameTableView gameTableView) {
        gameTableView.setOnActionChoice(EasyMock.anyObject());
        EasyMock.expectLastCall();

        gameTableView.setOnDevCardChoice(EasyMock.anyObject());
        EasyMock.expectLastCall();
    }
}
