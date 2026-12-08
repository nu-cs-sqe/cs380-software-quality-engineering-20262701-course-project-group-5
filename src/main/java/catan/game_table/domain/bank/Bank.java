package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.resource.*;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.mvc_util.Observed;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank extends Observed implements ResourceInventory{
    private final Map<Class<? extends ResourceStack>, ResourceStack> bankSupplies = new HashMap<>();
    private final List<DevelopmentType> developmentSupply;

    public Bank(List<ResourceStack> startingResources, List<DevelopmentType> startingDevelopments) {
        startingResources.forEach(this::storeResources);
        developmentSupply = new ArrayList<>(startingDevelopments);
    }

    @Override
    public void addResources(ResourceStack stack) {
        storeResources(stack);
    }

    @Override
    public boolean hasResources(ResourceStack stack) {
        return getResourceCount(stack.getClass()) >= stack.getSize();
    }

    @Override
    public void removeResources(ResourceStack stack) throws NotEnoughInventoryException {
        if (!hasResources(stack)) {
            throw new NotEnoughInventoryException("Attempted to remove " + stack.getSize() + " of type " + stack.getClass().getSimpleName());
        }
        bankSupplies.computeIfPresent(stack.getClass(), (type, stored) -> stored.subtract(stack));
    }

    public int getResourceCount(Class<? extends ResourceStack> resourceType) {
        if (!bankSupplies.containsKey(resourceType)) {
            return 0;
        }
        return bankSupplies.get(resourceType).getSize();
    }

    public DevelopmentType drawDevelopment() throws NotEnoughInventoryException {
        if (developmentSupply.isEmpty()){
            throw new NotEnoughInventoryException("Attempted to draw development card while bank has no developments in the deck");
        }
        DevelopmentType topDevelopment = developmentSupply.getFirst();
        developmentSupply.removeFirst();
        return topDevelopment;
    }

    public boolean hasDevelopmentsRemaining() {
        return !developmentSupply.isEmpty();
    }

    public int getDevelopmentCount() {
        return developmentSupply.size();
    }

    private void storeResources(ResourceStack stack) {
        bankSupplies.merge(stack.getClass(), stack, ResourceStack::add);
    }
}
