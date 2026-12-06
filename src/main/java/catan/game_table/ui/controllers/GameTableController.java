package catan.game_table.ui.controllers;

import catan.game_table.domain.GameController;
import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.events.*;
import catan.game_table.domain.match_model.GameSession;
import catan.game_table.ui.views.GameTableView;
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
    if(handledEvent.isPresent()) {
      Class<? extends Event> handledEventClass = handledEvent.get().getClass();
      if (handledEventClass == FreePlayEvent.class) {
        gameTableView.show();
        gameTableView.displayActionOptions();
      }
      else if(handledEventClass == DiceRollEvent.class || handledEventClass == ProductionEvent.class) {
        gameTableView.show();
      }
      else if(handledEventClass == WinEvent.class) {
        WinEvent winEvent = (WinEvent) handledEvent.get();
        gameTableView.displayWinner(winEvent.getColor());
      }
    }
  }
}
