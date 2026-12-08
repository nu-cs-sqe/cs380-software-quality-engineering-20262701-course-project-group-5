package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.player.PlayerInventory;

import java.util.Map;

public class PurchaseHelper {
    Map<Color, PlayerInventory> playerInventories;
    Bank bank;
    PlacementHelper placementHelper;

    public PurchaseHelper(Bank bank, Map<Color, PlayerInventory> playerInventories, PlacementHelper placementHelper){
        this.bank = bank;
        this.playerInventories = playerInventories;
        this.placementHelper = placementHelper;
    }

    public void buyDevelopment(Color color) throws NotEnoughInventoryException {
        
    }
}
