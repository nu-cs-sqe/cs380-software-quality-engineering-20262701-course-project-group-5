package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.resource.*;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class BankResourceDistributorTests {
    // ProduceResources tests
    // NOTE: Because these are mocked, there is no way for player to start with 2 wool. Shouldn't we just take that out?
    @Test
    public void ProduceResources_OneWoolOneGrainOneWoolForRed_AndOneWoolForRed_AndOneWoolForBlue_PaysOutToAllInventories() {
        ResourceInventory mockRedInventory = EasyMock.createMock(ResourceInventory.class);
        ResourceInventory mockBlueInventory = EasyMock.createMock(ResourceInventory.class);
        // Do I need to mock the color enum? I don't think so
        Map<Color, ResourceInventory> playerInventories = Map.of(
                Color.RED, mockRedInventory,
                Color.BLUE, mockBlueInventory
        );
        Bank mockBank = EasyMock.createMock(Bank.class);
        BankResourceDistributor testResourceDistributor = new BankResourceDistributor(playerInventories, mockBank);

        WoolResourceStack firstRedOrderFirstWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();
        GrainResourceStack firstRedOrderGrain = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack firstRedOrderSecondWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        List<ResourceStack> firstRedOrder = Arrays.asList(firstRedOrderFirstWool, firstRedOrderGrain, firstRedOrderSecondWool);
        List<ResourceStack> secondRedOrder = Arrays.asList(EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock());

        List<ResourceStack> blueOrder = Arrays.asList(EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock());

        testResourceDistributor.produceResources(Color.RED, firstRedOrder);
        testResourceDistributor.produceResources(Color.RED, secondRedOrder);
        testResourceDistributor.produceResources(Color.BLUE, blueOrder);

        // As long as addResources and removeResources haven't been called on either of the mock inventories yet, they won't be changed

        // Expect a call to

        testResourceDistributor.finalizeProduction();


    }
}
