package catan.game_table.domain.match_model;

import catan.game_table.domain.Color;
import catan.game_table.domain.bank.Bank;
import catan.game_table.domain.bank.PurchaseHelper;
import catan.game_table.domain.board.GameBoard;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.player.PlayerData;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.*;
import catan.game_table.domain.trade.BankTradeHelper;
import catan.game_table.domain.trade.PlayerTradeHelper;
import catan.game_table.domain.trade.TradeTurnContext;

import java.util.*;

public class GameSetup {
  public GameSession createGame(List<PlayerData> player) {
    GameBoard board = new GameBoard(Set.of(), Set.of(), Set.of());
    Bank bank = new Bank(List.copyOf(List.of(
            new GrainResourceStack(20),
            new WoolResourceStack(20),
            new OreResourceStack(20),
            new LumberResourceStack(20),
            new BrickResourceStack(20)
    )));

    Map<Color, ResourceInventory> inventories = new HashMap<>();
    for (PlayerData pdata : player) {
      inventories.put(pdata.color(), new PlayerInventory(new ArrayList<>(), new ArrayList<>(), new ArrayList<>()));
    }

    return new GameSession(
            new PlacementHelper(),
            // TODO: what even is a turn context anyway
            new PlayerTradeHelper(inventories, null),
            new PurchaseHelper(),
            new BankTradeHelper(board,
                    bank,
                    inventories,
                   null
            ));
  }
}
