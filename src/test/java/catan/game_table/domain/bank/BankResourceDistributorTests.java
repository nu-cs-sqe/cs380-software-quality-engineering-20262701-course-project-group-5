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

        WoolResourceStack firstRedOrderFirstWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).addMockedMethod("add", ResourceStack.class).createMock();
        GrainResourceStack firstRedOrderGrain = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack firstRedOrderSecondWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        WoolResourceStack secondRedOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        WoolResourceStack firstBlueOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        List<ResourceStack> firstRedOrder = List.of(firstRedOrderFirstWool, firstRedOrderGrain, firstRedOrderSecondWool);
        List<ResourceStack> secondRedOrder = List.of(secondRedOrderWool);

        List<ResourceStack> blueOrder = List.of(firstBlueOrderWool);

        WoolResourceStack firstRedWoolProduct = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(2).addMockedMethod("add", ResourceStack.class).createMock();
        EasyMock.expect(firstRedOrderFirstWool.add(firstRedOrderSecondWool)).andReturn(firstRedWoolProduct);

        WoolResourceStack finalRedWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(3).createMock();
        EasyMock.expect(firstRedWoolProduct.add(secondRedOrderWool)).andReturn(finalRedWoolStack);

        EasyMock.replay(firstRedOrderFirstWool, firstRedWoolProduct);

        testResourceDistributor.produceResources(Color.RED, firstRedOrder);
        testResourceDistributor.produceResources(Color.RED, secondRedOrder);
        testResourceDistributor.produceResources(Color.BLUE, blueOrder);

        EasyMock.expect(mockBank.getResourceCount(firstRedOrderFirstWool.getClass())).andReturn(4);
        EasyMock.expect(mockBank.getResourceCount(firstRedOrderGrain.getClass())).andReturn(3);

        mockRedInventory.addResources(finalRedWoolStack);
        EasyMock.expectLastCall();
        mockRedInventory.addResources(firstRedOrderGrain);
        EasyMock.expectLastCall();
        mockBlueInventory.addResources(firstBlueOrderWool);
        EasyMock.expectLastCall();

        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        testResourceDistributor.finalizeProduction();

        //EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank, firstRedOrderFirstWool, firstRedWoolProduct);
    }
}
