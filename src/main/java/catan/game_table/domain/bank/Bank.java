package catan.game_table.domain.bank;

import catan.game_table.domain.development.Development;
import catan.game_table.domain.resource.BrickResourceStack;
import catan.game_table.domain.resource.ResourceInventory;
import catan.game_table.domain.resource.ResourceStack;
import catan.mvc_util.Observed;
import java.util.List;

public class Bank extends Observed {
    public Bank(List<ResourceStack> startingResources, List<Development> startingDevelopments){

    }

    public void AddResources(ResourceStack stack){

    }

    public int GetResourceCount(Class<? extends ResourceStack> resourceType){
        return 0;
    }
}
