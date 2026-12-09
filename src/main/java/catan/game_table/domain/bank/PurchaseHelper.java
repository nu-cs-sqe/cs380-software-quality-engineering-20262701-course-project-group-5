package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.*;

import java.util.List;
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
        if (! bank.hasDevelopmentsRemaining()){
            throw new NotEnoughInventoryException(color.name() + "player attempted to buy a development card, but bank has no developments remaining");
        }
        PlayerInventory purchasingPlayer = playerInventories.get(color);

        OreResourceStack oreCost = new OreResourceStack(1);
        GrainResourceStack grainCost = new GrainResourceStack(1);
        WoolResourceStack woolCost = new WoolResourceStack(1);

        if (! canAfford(purchasingPlayer, PieceCosts.DEVELOPMENT.getCost())){
            throw new NotEnoughInventoryException(color.name() + "player attempted to buy a development card, but doesn't have the necessary resources");
        }
        purchasingPlayer.removeResources(oreCost);
        purchasingPlayer.removeResources(grainCost);
        purchasingPlayer.removeResources(woolCost);
        bank.addResources(oreCost);
        bank.addResources(grainCost);
        bank.addResources(woolCost);
        purchasingPlayer.addDevelopment(bank.drawDevelopment());
    }

    private boolean canAfford(PlayerInventory purchasingPLayer, List<ResourceStack> cost) {
        for (ResourceStack priceStack : cost){
            if (! purchasingPLayer.hasResources(priceStack)){
                return false;
            }
        }
        return true;
    }

    private enum PieceCosts{
        DEVELOPMENT (List.of(new OreResourceStack(1), new GrainResourceStack(1), new WoolResourceStack(1))),
        ROAD (List.of(new BrickResourceStack(1), new LumberResourceStack(1))),
        SETTLEMENT (List.of(new BrickResourceStack(1), new LumberResourceStack(1), new GrainResourceStack(1), new WoolResourceStack(1))),
        CITY (List.of(new GrainResourceStack(2), new OreResourceStack(3)));

        private final List<ResourceStack> cost;

        PieceCosts(List<ResourceStack> cost){
            this.cost = cost;
        }

        public List<ResourceStack> getCost(){
            return cost;
        }
    }
}
