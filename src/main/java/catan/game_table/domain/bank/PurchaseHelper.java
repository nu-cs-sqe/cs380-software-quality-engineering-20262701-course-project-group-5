package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.board.Location;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.piece.City;
import catan.game_table.domain.piece.Piece;
import catan.game_table.domain.piece.Road;
import catan.game_table.domain.piece.Settlement;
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
            throw new NotEnoughInventoryException(
                    color.name() + " player attempted to buy a development card, but bank has no developments remaining");
        }

        PlayerInventory purchasingPlayerInventory = playerInventories.get(color);

        if (! canAfford(purchasingPlayerInventory, PieceCosts.DEVELOPMENT.cost)){
            throw new NotEnoughInventoryException(
                    color.name() + " player attempted to buy a development card, but doesn't have the necessary resources");
        }

        collectPayment(purchasingPlayerInventory, PieceCosts.DEVELOPMENT.cost);
        purchasingPlayerInventory.addDevelopment(bank.drawDevelopment());
    }

    public <T extends Piece> void build(Color buyerColor, T piece, Location location) throws NotEnoughInventoryException, InvalidPlacementException {
        PlayerInventory purchasingPlayerInventory = playerInventories.get(buyerColor);

        if (! purchasingPlayerInventory.hasPiece(piece)){
            throw new NotEnoughInventoryException(
                    buyerColor.name() + " tried to buy a " + piece.getClass().getSimpleName() + ", but doesn't have a matching piece");
        }

        List<ResourceStack> pieceCost;
        switch (piece){
            case Road r -> pieceCost = PieceCosts.ROAD.cost;
            case Settlement s -> pieceCost = PieceCosts.SETTLEMENT.cost;
            case City c -> pieceCost = PieceCosts.CITY.cost;
            default -> throw new IllegalArgumentException("Cannot build a " + Piece.class.getSimpleName());
        }

        if (! canAfford(purchasingPlayerInventory, pieceCost)){
            throw new NotEnoughInventoryException(
                    buyerColor.name() + " tried to buy a " + piece.getClass().getSimpleName() + ", but didn't have the required resources");
        }

        if (placementHelper.getAndCacheValidSpots(piece).isEmpty()){
            throw new InvalidPlacementException(
                    buyerColor.name() + " tried to place a " + piece.getClass().getSimpleName() + " in an invalid location");
        }

        collectPayment(purchasingPlayerInventory, pieceCost);
        purchasingPlayerInventory.removePiece(piece);
    }

    private void collectPayment(PlayerInventory buyerInventory, List<ResourceStack> cost) throws NotEnoughInventoryException {
        for (ResourceStack stack : cost) {
            buyerInventory.removeResources(stack);
            bank.addResources(stack);
        }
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
    }
}
