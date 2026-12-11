package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.resource.*;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BankResourceDistributorTests {
    // ProduceResources tests

    @Test
    public void ProduceResources_OneWoolOneGrainOneWoolForRed_AndOneWoolForRed_AndOneWoolForBlue_AndBankHasEnoughForAll_PaysOutToAllInventories() {
        ResourceInventory mockRedInventory = EasyMock.createMock(ResourceInventory.class);
        ResourceInventory mockBlueInventory = EasyMock.createMock(ResourceInventory.class);
        Map<Color, ResourceInventory> playerInventories = Map.of(
                Color.RED, mockRedInventory,
                Color.BLUE, mockBlueInventory
        );
        Bank mockBank = EasyMock.createMock(Bank.class);
        BankResourceDistributor testResourceDistributor = new BankResourceDistributor(playerInventories, mockBank);

        WoolResourceStack firstRedOrderFirstWool = EasyMock.createMockBuilder(WoolResourceStack.class)
                .withConstructor(1)
                .addMockedMethod("add", ResourceStack.class)
                .createMock();
        GrainResourceStack firstRedOrderGrain = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack firstRedOrderSecondWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        WoolResourceStack secondRedOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        WoolResourceStack firstBlueOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        List<ResourceStack> firstRedOrder = List.of(firstRedOrderFirstWool, firstRedOrderGrain, firstRedOrderSecondWool);
        List<ResourceStack> secondRedOrder = List.of(secondRedOrderWool);

        List<ResourceStack> blueOrder = List.of(firstBlueOrderWool);

        WoolResourceStack firstRedWoolProduct = EasyMock.createMockBuilder(WoolResourceStack.class)
                .withConstructor(2)
                .addMockedMethod("add", ResourceStack.class)
                .createMock();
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
        try {
            mockBank.removeResources(finalRedWoolStack);
            mockBank.removeResources(firstRedOrderGrain);
            mockBank.removeResources(firstBlueOrderWool);
        }
        catch (NotEnoughInventoryException e){
            System.out.println("Test resource removal from bank failed with exception " + e.getClass().getSimpleName());
        }

        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        testResourceDistributor.finalizeProduction();

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank, firstRedOrderFirstWool, firstRedWoolProduct);
    }

    @Test
    public void FinalizeProduction_WoolShortageAndBlueRequestsZero_GivesRemainingWoolToRed() {
        ResourceInventory mockRedInventory = EasyMock.createMock(ResourceInventory.class);
        ResourceInventory mockBlueInventory = EasyMock.createMock(ResourceInventory.class);

        Map<Color, ResourceInventory> playerInventories = Map.of(
                Color.RED, mockRedInventory,
                Color.BLUE, mockBlueInventory
        );
        Bank mockBank = EasyMock.createMock(Bank.class);
        BankResourceDistributor testResourceDistributor = new BankResourceDistributor(playerInventories, mockBank);

        WoolResourceStack redOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class)
                .withConstructor(2)
                .addMockedMethod("subtract", int.class)
                .createMock();
        OreResourceStack redOrderOre = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();

        GrainResourceStack blueOrderGrain = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack blueOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class)
                .withConstructor(0)
                .addMockedMethod("subtract", int.class)
                .createMock();

        List<ResourceStack> redOrder = List.of(redOrderWool, redOrderOre);

        List<ResourceStack> blueOrder = List.of(blueOrderGrain, blueOrderWool);

        WoolResourceStack producedRedWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();
        EasyMock.expect(redOrderWool.subtract(1)).andReturn(producedRedWoolStack);

        testResourceDistributor.produceResources(Color.RED, redOrder);
        testResourceDistributor.produceResources(Color.BLUE, blueOrder);

        EasyMock.expect(mockBank.getResourceCount(redOrderWool.getClass())).andReturn(1).andStubReturn(0);
        EasyMock.expect(mockBank.getResourceCount(redOrderOre.getClass())).andReturn(0).andStubReturn(1);
        EasyMock.expect(mockBank.getResourceCount(blueOrderGrain.getClass())).andReturn(3).andStubReturn(2);

        mockRedInventory.addResources(producedRedWoolStack);
        EasyMock.expectLastCall();
        mockBlueInventory.addResources(blueOrderGrain);
        EasyMock.expectLastCall();
        try {
            mockBank.removeResources(producedRedWoolStack);
            mockBank.removeResources(blueOrderGrain);
        }
        catch (NotEnoughInventoryException e){
            System.out.println("Test resource removal from bank failed with exception " + e.getClass().getSimpleName());
        }

        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank, redOrderWool, blueOrderWool);

        testResourceDistributor.finalizeProduction();
        testResourceDistributor.finalizeProduction();

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank, redOrderWool, blueOrderWool);
    }

    @Test
    public void ProduceResources_OneWoolOneGrainForRed_AndOneWoolForBlue_AndBankHasNotEnoughWool_PaysOutToNoWool_PaysOutAllOthers() {
        ResourceInventory mockRedInventory = EasyMock.createMock(ResourceInventory.class);
        ResourceInventory mockBlueInventory = EasyMock.createMock(ResourceInventory.class);

        Map<Color, ResourceInventory> playerInventories = Map.of(
                Color.RED, mockRedInventory,
                Color.BLUE, mockBlueInventory
        );
        Bank mockBank = EasyMock.createMock(Bank.class);
        BankResourceDistributor testResourceDistributor = new BankResourceDistributor(playerInventories, mockBank);

        WoolResourceStack redOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();
        GrainResourceStack redOrderGrain = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();

        WoolResourceStack blueOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        List<ResourceStack> redOrder = List.of(redOrderWool, redOrderGrain);

        List<ResourceStack> blueOrder = List.of(blueOrderWool);

        testResourceDistributor.produceResources(Color.RED, redOrder);
        testResourceDistributor.produceResources(Color.BLUE, blueOrder);

        EasyMock.expect(mockBank.getResourceCount(redOrderWool.getClass())).andReturn(1).andStubReturn(2);
        EasyMock.expect(mockBank.getResourceCount(redOrderGrain.getClass())).andReturn(3).andStubReturn(2);

        mockRedInventory.addResources(redOrderGrain);
        EasyMock.expectLastCall();
        try {
            mockBank.removeResources(redOrderGrain);
        }
        catch (NotEnoughInventoryException e){
            System.out.println("Test resource removal from bank failed with exception " + e.getClass().getSimpleName());
        }

        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        testResourceDistributor.finalizeProduction();
        testResourceDistributor.finalizeProduction();

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank);
    }

    @Test
    @ResourceLock(Resources.SYSTEM_OUT)
    public void FinalizeProduction_BankWithdrawalFails_ReportsFailureAndCreditsNothing() throws NotEnoughInventoryException {
        ResourceInventory mockRedInventory = EasyMock.createMock(ResourceInventory.class);
        Bank mockBank = EasyMock.createMock(Bank.class);
        BankResourceDistributor distributor = new BankResourceDistributor(Map.of(Color.RED, mockRedInventory), mockBank);
        WoolResourceStack wool = new WoolResourceStack(1);

        EasyMock.expect(mockBank.getResourceCount(WoolResourceStack.class)).andReturn(2);
        mockBank.removeResources(wool);
        EasyMock.expectLastCall().andThrow(new NotEnoughInventoryException("Bank withdrawal failed"));
        EasyMock.replay(mockRedInventory, mockBank);

        distributor.produceResources(Color.RED, List.of(wool));
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        try (PrintStream capturedOutput = new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capturedOutput);
            distributor.finalizeProduction();
        } finally {
            System.setOut(originalOutput);
        }

        assertTrue(output.toString(StandardCharsets.UTF_8).contains("bank has run out of resources while paying out WoolResourceStack"));
        EasyMock.verify(mockRedInventory, mockBank);
    }

    // AbortProduction tests

    @Test
    public void AbortProduction_OneWoolForRed_AnsOneGrainForBlue_Abort_OneOreForBlue_ThenFinalize_BlueGainsOneOre() {
        ResourceInventory mockRedInventory = EasyMock.createMock(ResourceInventory.class);
        ResourceInventory mockBlueInventory = EasyMock.createMock(ResourceInventory.class);

        Map<Color, ResourceInventory> playerInventories = Map.of(
                Color.RED, mockRedInventory,
                Color.BLUE, mockBlueInventory
        );
        Bank mockBank = EasyMock.createMock(Bank.class);
        BankResourceDistributor testResourceDistributor = new BankResourceDistributor(playerInventories, mockBank);

        WoolResourceStack firstRedOrderWool = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        GrainResourceStack firstBlueOrderGrain = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();

        List<ResourceStack> firstRedOrder = List.of(firstRedOrderWool);

        List<ResourceStack> firstBlueOrder = List.of(firstBlueOrderGrain);

        testResourceDistributor.produceResources(Color.RED, firstRedOrder);
        testResourceDistributor.produceResources(Color.BLUE, firstBlueOrder);

        testResourceDistributor.abortProduction();

        OreResourceStack secondBlueOrderOre = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();

        List<ResourceStack> secondBlueOrder = List.of(secondBlueOrderOre);

        testResourceDistributor.produceResources(Color.BLUE, secondBlueOrder);

        EasyMock.expect(mockBank.getResourceCount(firstRedOrderWool.getClass())).andReturn(3);
        EasyMock.expect(mockBank.getResourceCount(firstBlueOrderGrain.getClass())).andReturn(2);
        EasyMock.expect(mockBank.getResourceCount(secondBlueOrderOre.getClass())).andReturn(2);

        mockBlueInventory.addResources(secondBlueOrderOre);
        EasyMock.expectLastCall();
        try {
            mockBank.removeResources(secondBlueOrderOre);
        }
        catch (NotEnoughInventoryException e){
            System.out.println("Test resource removal from bank failed with exception " + e.getClass().getSimpleName());
        }

        EasyMock.replay(mockBlueInventory, mockBank);

        testResourceDistributor.finalizeProduction();

        EasyMock.verify(mockBlueInventory, mockBank);
    }
}
