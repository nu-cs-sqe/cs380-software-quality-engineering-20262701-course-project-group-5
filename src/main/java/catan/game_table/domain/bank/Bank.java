package catan.game_table.domain.bank;

import catan.game_table.domain.development.Development;
import catan.game_table.domain.resource.*;
import catan.mvc_util.Observed;
import java.util.List;

public class Bank extends Observed {
    private BrickResourceStack brickSupply;
    private GrainResourceStack grainSupply;
    private LumberResourceStack lumberSupply;
    private OreResourceStack oreSupply;
    private WoolResourceStack woolSupply;

    public Bank(List<ResourceStack> startingResources, List<Development> startingDevelopments){
        assignResourceStacksToFields(startingResources);
    }

    public void addResources(ResourceStack stack){
        ResourceStack stackToAddTo = findBankSupplyOfType(stack.getClass());
        assignResourceStackToField(stackToAddTo.add(stack));
    }

    public int getResourceCount(Class<? extends ResourceStack> resourceType){
        return findBankSupplyOfType(resourceType).getSize();
    }

    private ResourceStack findBankSupplyOfType(Class<? extends ResourceStack> stackType) {
        // I wish this could be done with a switch statement,
        // but Java only supports that with instances of classes, not the class object itself
        if (stackType.equals(BrickResourceStack.class)){
            return brickSupply;
        }
        else if (stackType.equals(GrainResourceStack.class)){
            return grainSupply;
        }
        else if (stackType.equals(LumberResourceStack.class)){
            return lumberSupply;
        }
        else if (stackType.equals(OreResourceStack.class)){
            return oreSupply;
        }
        else if (stackType.equals(WoolResourceStack.class)){
            return woolSupply;
        }
        else{ // Impossible resource type
            System.out.println("Impossible resource type: " + stackType.getSimpleName());
            return new BrickResourceStack(0);
        }
    }

    private void assignResourceStacksToFields(List<ResourceStack> stackList){
        for (ResourceStack stack : stackList){
            assignResourceStackToField(stack);
        }
    }

    private void assignResourceStackToField(ResourceStack stack) {
        switch (stack){
            case BrickResourceStack startingBrickStack: {
                brickSupply = startingBrickStack;
                break;
            }
            case GrainResourceStack startingGrainStack: {
                grainSupply = startingGrainStack;
                break;
            }
            case LumberResourceStack startingLumberStack: {
                lumberSupply = startingLumberStack;
                break;
            }
            case OreResourceStack startingOreStack: {
                oreSupply = startingOreStack;
                break;
            }
            case WoolResourceStack startingWoolStack: {
                woolSupply = startingWoolStack;
                break;
            }
            default:
                System.out.println("Impossible resource type in the bank");
        }
    }
}
