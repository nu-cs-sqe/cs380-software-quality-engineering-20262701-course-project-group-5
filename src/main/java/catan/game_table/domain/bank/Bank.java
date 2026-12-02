package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.development.Development;
import catan.game_table.domain.resource.*;
import catan.mvc_util.Observed;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Bank extends Observed {
    private final Map<Class<? extends ResourceStack>, ResourceStack> bankSupplies;

    public Bank(List<ResourceStack> startingResources, List<Development> startingDevelopments){
        bankSupplies = new HashMap<Class<? extends ResourceStack>, ResourceStack>();
        assignResourceStacksToSupply(startingResources);
    }

    public void addResources(ResourceStack stack){
        ResourceStack currentSupply = bankSupplies.get(stack.getClass());
        ResourceStack combinedSupply = currentSupply.add(stack);
        bankSupplies.put(stack.getClass(), combinedSupply);
    }

    public int getResourceCount(Class<? extends ResourceStack> resourceType){
        return bankSupplies.get(resourceType).getSize();
    }

    private void assignResourceStacksToSupply(List<ResourceStack> stackList){
        for (ResourceStack stack : stackList){
            bankSupplies.put(stack.getClass(), stack);
        }
    }
}
