package catan.game_table.ui.controllers;

import catan.game_table.domain.Color;
import catan.game_table.domain.Dice;
import catan.game_table.domain.GameController;
import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.events.*;
import catan.game_table.domain.match_model.GameSession;
import catan.game_table.ui.views.GameTableView;
import java.util.List;
import java.util.Optional;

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
            ProductionEvent.class,
            WinEvent.class);
  }

  @Override
  protected void updateWithoutEvent() {
    gameTableView.show();
  }

  @Override
  protected boolean canHandleEventType(Event event) {
    return validEventTypes.contains(event.getClass());
  }

  @Override
  protected void startHandlingEvent() {
    Class<? extends Event> handledEventClass = handledEvent.get().getClass();
    if (handledEventClass == FreePlayEvent.class) {
      gameTableView.show();
      gameTableView.displayActionOptions();
    }
    else if(handledEventClass == DiceRollEvent.class || handledEventClass == ProductionEvent.class) {
      gameTableView.show();
    }
    else {
      WinEvent winEvent = (WinEvent) handledEvent.get();
      gameTableView.displayWinner(winEvent.getColor());
    }
  }
  protected void handleTradeSelect() {
    Color playerColor = gameSession.getCurrentPlayer();
    InitiateTradeEvent initiateTradeEvent = new InitiateTradeEvent(playerColor, Optional.empty());
    gameSession.queueLaterEvent(initiateTradeEvent);
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  protected void handleDevSelect(DevelopmentType devCardType) {
    Color playerColor = gameSession.getCurrentPlayer();
    DevelopmentPlayEvent developmentPlayEvent = new DevelopmentPlayEvent(devCardType, playerColor);
    gameSession.queueLaterEvent(developmentPlayEvent);
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  public void handlePurchaseSelect() {
    Color playerColor = gameSession.getCurrentPlayer();
    PurchaseEvent purchaseEvent = new PurchaseEvent(playerColor);
    gameSession.queueLaterEvent(purchaseEvent);
    queueFreePlay(playerColor);
    super.finishHandlingEvent();
  }

  public void handleDiceRoll() {
    Dice dice = gameTableHolder.getDice();
    int rolledNum = dice.roll();
    Color playerColor = gameSession.getCurrentPlayer();
    gameTableView.displayDiceRoll(playerColor, rolledNum);
    if(rolledNum == 7) {
      DiscardEvent discardEvent = new DiscardEvent();
      gameSession.queueLaterEvent(discardEvent);
    }
    else {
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
    gameTableView.displayProducedResources();
    super.finishHandlingEvent();
  }

  private void queueFreePlay(Color playerColor) {
    FreePlayEvent freePlayEvent = new FreePlayEvent(playerColor);
    gameSession.queueLaterEvent(freePlayEvent);
  }
}
