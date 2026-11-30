package catan.game_table.domain.bank;

import catan.game_table.domain.development.Development;
import catan.game_table.domain.resource.BrickResourceStack;
import catan.game_table.domain.resource.ResourceInventory;
import catan.game_table.domain.resource.ResourceStack;
import catan.mvc_util.Observed;
import java.util.List;

public class Bank extends Observed {
    private List<ResourceStack> bankResources;

    // I don't love the way this works. I wish we could just have one field in the bank
    // for each ResourceStack, one of each type, but I understand that's less extensible
    public Bank(List<ResourceStack> startingResources, List<Development> startingDevelopments){
        bankResources = startingResources;
        //Starting devs go here eventually

        // Should we just unleash this class and allow it to call stuff in ResourceStack as much as it wants?
        // Because ResourceStacks create new ResourceStacks whenever added to or subtracted from,
        // dependency injection doesn't seem possible here
        // because once you add to it, the original dependency you passed in will no longer be in use by the bank
        // TODO: gotta solve this
    }

    public void AddResources(ResourceStack stack){

    }

    public int GetResourceCount(Class<? extends ResourceStack> resourceType){
        return 0;
    }
}
