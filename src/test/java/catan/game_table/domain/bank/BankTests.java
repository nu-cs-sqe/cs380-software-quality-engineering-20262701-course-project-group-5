package catan.game_table.domain.bank;

import catan.game_table.domain.development.Development;
import catan.game_table.domain.resource.ResourceStack;
import catan.game_table.domain.resource.BrickResourceStack;
import catan.game_table.domain.resource.GrainResourceStack;
import catan.game_table.domain.resource.LumberResourceStack;
import catan.game_table.domain.resource.OreResourceStack;
import catan.game_table.domain.resource.WoolResourceStack;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BankTests {
    //addResources tests
    @Test
    public void AddResources_OneOre_WithFourWool_HasOneOre() {
        Bank testBank = new Bank(MakeStartingMockedResourceStacks(), new ArrayList<Development>());

        OreResourceStack mockAddStack = EasyMock.createMock(OreResourceStack.class);



        testBank.AddResources(new OreResourceStack(1));

        int expectedWoolCount = 4;
        int expectedOreCount = 1;

        assertEquals(expectedWoolCount, testBank.GetResourceCount(WoolResourceStack.class));
        assertEquals(expectedOreCount, testBank.GetResourceCount(OreResourceStack.class));
    }

    public enum ResourcePositionsInTestInventories{
        BRICK,
        GRAIN,
        LUMBER,
        ORE,
        WOOL
    }

    public ResourceStack MockAdd(ResourceStack mockStack, ResourceStack otherMockStack){
        ResourceStack resultStack = switch (mockStack) {
            case BrickResourceStack brickResourceStack -> EasyMock.createMock(BrickResourceStack.class);
            case GrainResourceStack grainResourceStack -> EasyMock.createMock(GrainResourceStack.class);
            case LumberResourceStack lumberResourceStack -> EasyMock.createMock(LumberResourceStack.class);
            case OreResourceStack oreResourceStack -> EasyMock.createMock(OreResourceStack.class);
            case WoolResourceStack woolResourceStack -> EasyMock.createMock(WoolResourceStack.class);
            case null, default -> EasyMock.createMock(WoolResourceStack.class);
        };
        //Very brute-force-y. Is this bad?
        EasyMock.expect(mockStack.add(otherMockStack)).andReturn(resultStack);
        EasyMock.replay(mockStack);
        return resultStack;
    }

    public List<ResourceStack> MakeStartingRealResourceStacks(int brickCount, int grainCount, int lumberCount, int oreCount, int woolCount){
        BrickResourceStack startingBricks = new BrickResourceStack(brickCount);
        GrainResourceStack startingGrain = new GrainResourceStack(grainCount);
        LumberResourceStack startingLumber = new LumberResourceStack(lumberCount);
        OreResourceStack startingOre = new OreResourceStack(oreCount);
        WoolResourceStack startingWool = new WoolResourceStack(woolCount);
        return new ArrayList<ResourceStack>(Arrays.asList(startingBricks, startingGrain, startingLumber, startingOre, startingWool));
    }

    public List<ResourceStack> MakeStartingMockedResourceStacks(){
        BrickResourceStack startingBricks = EasyMock.createMock(BrickResourceStack.class);
        GrainResourceStack startingGrain = EasyMock.createMock(GrainResourceStack.class);
        LumberResourceStack startingLumber = EasyMock.createMock(LumberResourceStack.class);
        OreResourceStack startingOre = EasyMock.createMock(OreResourceStack.class);
        WoolResourceStack startingWool = EasyMock.createMock(WoolResourceStack.class);
        return new ArrayList<ResourceStack>(Arrays.asList(startingBricks, startingGrain, startingLumber, startingOre, startingWool));
    }
}
