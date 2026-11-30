package catan.game_table.domain.bank;

import catan.game_table.domain.development.Development;
import catan.game_table.domain.resource.BrickResourceStack;
import catan.game_table.domain.resource.ResourceInventory;
import catan.game_table.domain.resource.ResourceStack;
import catan.mvc_util.Observed;
import java.util.List;

public class Bank extends Observed {
    private final List<ResourceStack> bankResources;

    // I don't love the way this works. I wish we could just have one field in the bank
    // for each ResourceStack, one of each type, but I understand that's less extensible.
    // If there is ever more than one of the same type of ResourceStack in here though, we're done for...
    public Bank(List<ResourceStack> startingResources, List<Development> startingDevelopments){
        bankResources = startingResources;
        //Starting devs go here eventually

        // Should we just unleash this class and allow it to call stuff in ResourceStack as much as it wants?
        // Because ResourceStacks create new ResourceStacks whenever added to or subtracted from,
        // dependency injection doesn't seem possible here
        // because once you add to it, the original dependency you passed in will no longer be in use by the bank
        // Answer: Just make sure the new "ResourceStack" it creates is also a mock you have a reference to
        // Wheels within wheels...
    }

    public void AddResources(ResourceStack stack){
        try {
            ResourceStack currentStack = FindStackOfType(stack.getClass());
            ResourceStack newStack = currentStack.add(stack);
            bankResources.remove(currentStack);
            bankResources.add(newStack);
        }
        catch (Exception e) {
            //Commit a cardinal sin...
        }
    }

    public int GetResourceCount(Class<? extends ResourceStack> resourceType){
        try {
            return FindStackOfType(resourceType).getSize();
        }
        catch (Exception e) {
            //Still a cardinal sin IMO
            return 0;
        }
    }

    private ResourceStack FindStackOfType(Class<? extends ResourceStack> stackType) throws Exception{
        for(ResourceStack stack : bankResources){
            if (stack.getClass().equals(stackType)){
                return stack;
            }
        }
        throw new Exception("Yikes I don't even know how to handle this yet...");
    }
}
