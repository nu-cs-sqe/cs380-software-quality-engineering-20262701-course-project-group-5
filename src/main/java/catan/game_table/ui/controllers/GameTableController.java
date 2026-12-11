package catan.game_table.ui.controllers;

import catan.game_table.domain.*;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.events.*;
import catan.game_table.domain.player.GamePlayer;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.ui.views.GameTableView;
import javafx.util.Pair;

import java.util.List;

public class GameTableController extends GameController {
  public final GameTableView gameTableView;
  public final GameTableHolder gameTableHolder;
  private final List<Class<?>> validEventTypes;

  public GameTableController(GameTableView gameTableView,
                             GameSession gameSession,
                             GameTableHolder gameTableHolder) {
    super(gameSession);
    this.gameTableView = gameTableView;
    this.gameTableHolder = gameTableHolder;
    this.validEventTypes =  List.of(
            FreePlayEvent.class,
            DiceRollEvent.class,
            ProductionEvent.class);
    this.gameTableView.setOnActionChoice(this::onActionSelect);
    this.gameTableView.setOnDevCardChoice(this::onDevTypeSelect);
  }

  @Override
  protected void updateWithoutEvent() {
    Color playerColor =gameSession.getCurrentPlayerColor();
    GamePlayer gamePlayer = gameSession.getPlayerWithColor(playerColor);
    PlayerData playerData = gamePlayer.getPlayerData();
    gameTableView.show(playerData);
  }

  @Override
  protected boolean canHandleEventType(Event event) {
    return validEventTypes.contains(event.getClass());
  }

  @Override
  protected void startHandlingEvent() {
    Class<? extends Event> handledEventClass = handledEvent.get().getClass();
    if (handledEventClass == FreePlayEvent.class) {
      GamePlayer gamePlayer = gameSession.getPlayerWithColor(gameSession.getCurrentPlayerColor());
      PlayerData playerData = gamePlayer.getPlayerData();
      gameTableView.show(playerData);
      gameTableView.displayActionOptions(gameSession.getGamePhase());
    }
    else if(handledEventClass == DiceRollEvent.class || handledEventClass == ProductionEvent.class) {
      GamePlayer gamePlayer = gameSession.getPlayerWithColor(gameSession.getCurrentPlayerColor());
      PlayerData playerData = gamePlayer.getPlayerData();
      gameTableView.show(playerData);
    }
    else {
      throw new IllegalStateException("Unexpected value: " + handledEvent.get());
    }
  }

  protected void handleTradeSelect() {
    Color playerColor = gameSession.getCurrentPlayerColor();
    InitiateTradeEvent initiateTradeEvent = new InitiateTradeEvent(playerColor);
    gameSession.queueLaterEvent(initiateTradeEvent);
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  protected void handleDevSelect(DevelopmentType devCardType) {
    Color playerColor = gameSession.getCurrentPlayerColor();
    DevelopmentPlayEvent developmentPlayEvent = new DevelopmentPlayEvent(devCardType, playerColor);
    gameSession.queueLaterEvent(developmentPlayEvent);
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  public void handlePurchaseSelect() {
    Color playerColor = gameSession.getCurrentPlayerColor();
    PurchaseEvent purchaseEvent = new PurchaseEvent(playerColor);
    gameSession.queueLaterEvent(purchaseEvent);
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  public void handleDiceRoll() {
    Dice dice = gameTableHolder.getDice();
    int rolledNum = dice.roll();
    Color playerColor = gameSession.getCurrentPlayerColor();
    gameTableView.displayDiceRoll(playerColor, rolledNum);
    if(rolledNum != 7) {
      ProductionEvent productionEvent = new ProductionEvent(rolledNum);
      gameSession.queueLaterEvent(productionEvent);
    }
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  public void handleProduction() {
    ProductionEvent productionEvent = (ProductionEvent) handledEvent.get();
    int rolledToken = productionEvent.getRolledToken();
    GameBoard gameBoard = gameTableHolder.getGameBoard();
    gameBoard.produceResourcesForToken(rolledToken);
    GamePlayer activePlayer = gameSession.getPlayerWithColor(gameSession.getCurrentPlayerColor());
    gameTableView.refresh(activePlayer);
    super.finishHandlingEvent();
  }

  public void handleViewSelect() {
    GameBoard board = gameTableHolder.getGameBoard();
    gameTableView.displayBoard(board);
  }

  public void onActionSelect(String playerInput) {
    GamePhase gamePhase = gameSession.getGamePhase();
    if(gamePhase == GamePhase.REGULAR) {
      onActionSelectRegular(playerInput);
    }
    else {
      onActionSelectSetup(playerInput);
    }
  }

  private void onActionSelectRegular(String playerInput) {
    switch (playerInput) {
      case "1":
        GamePlayer activePlayer = gameSession.getPlayerWithColor(gameSession.getCurrentPlayerColor());
        PlayerInventory playerInventory = activePlayer.getInventory();
        List<DevelopmentType> devCards = playerInventory.getDevelopments();
        gameTableView.displayDevCardOptions(devCards);
        break;
      case "2":
        handleDiceRoll();
        break;
      case "3":
        handlePurchaseSelect();
        break;
      case "4":
        handleTradeSelect();
        break;
      case "5":
        handleViewSelect();
        break;
      default:
        gameTableView.showError("Please input one of the displayed numbers to take an action.");
        gameTableView.displayActionOptions(gameSession.getGamePhase());
    }
  }

  private void onActionSelectSetup(String playerInput) {
    switch (playerInput) {
      case "1":
        handleDiceRoll();
        break;
      case "2":
        handleViewSelect();
        break;
      default:
        gameTableView.showError("Please input one of the displayed numbers to take an action.");
        gameTableView.displayActionOptions(gameSession.getGamePhase());
    }
  }

  private void queueFreePlay(Color playerColor) {
    FreePlayEvent freePlayEvent = new FreePlayEvent(playerColor);
    gameSession.queueLaterEvent(freePlayEvent);
  }

  public void onDevTypeSelect(Pair<String, List<DevelopmentType>> devSelection) {
    String playerAction = devSelection.getKey();
    List<DevelopmentType> devCards = devSelection.getValue();
    int cardChoice = Integer.parseInt(playerAction);
    if (cardChoice >= 0 && cardChoice < devCards.size()) {
      handleDevSelect(devCards.get(cardChoice));
    }
    else {
      gameTableView.showError("Enter a valid number.");
      gameTableView.displayDevCardOptions(devCards);
    }
  }
}
