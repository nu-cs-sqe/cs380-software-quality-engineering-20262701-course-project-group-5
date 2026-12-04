package catan.game_table.ui.controllers;

import catan.game_table.domain.GameController;
import catan.game_table.domain.GameTableHolder;
import catan.game_table.domain.events.Event;
import catan.game_table.domain.match_model.GameSession;
import catan.game_table.ui.views.GameTableView;

public class GameTableController extends GameController {
  public final GameTableView gameTableView;
  public final GameTableHolder gameTableHolder;

  public GameTableController(GameTableView gameTableView, GameSession gameSession, GameTableHolder gameTableHolder) {
    super(gameSession);
    this.gameTableView = gameTableView;
    this.gameTableHolder = gameTableHolder;
  }

  @Override
  protected void updateWithoutEvent() {
    gameTableView.refresh();
  }

  @Override
  protected boolean canHandleEventType(Event event) {
    return true;
  }
}
