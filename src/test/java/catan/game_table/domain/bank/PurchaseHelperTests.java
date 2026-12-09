package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.GrainResourceStack;
import catan.game_table.domain.resource.OreResourceStack;
import catan.game_table.domain.resource.WoolResourceStack;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class PurchaseHelperTests {
    // BuyDevelopment tests

    @Test
    public void BuyDevelopment_RedBuysDevelopment_RedHasRequiredResources_AndBlueHasRequiredResources_RedGetsDevelopmentCard() throws NotEnoughInventoryException{
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        PlayerInventory mockBlueInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory, Color.BLUE, mockBlueInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        // We use real ResourceStacks because none of their methods are used, they're just used as data objects
        // And we are already assuming that the size related methods are working
        OreResourceStack oneOreStack = new OreResourceStack(1);
        GrainResourceStack oneGrainStack = new GrainResourceStack(1);
        WoolResourceStack oneWoolStack = new WoolResourceStack(1);

        EasyMock.expect(mockBank.hasDevelopmentsRemaining()).andReturn(true);

        EasyMock.expect(mockRedInventory.hasResources(oneOreStack)).andReturn(true);
        EasyMock.expect(mockRedInventory.hasResources(oneGrainStack)).andReturn(true);
        EasyMock.expect(mockRedInventory.hasResources(oneWoolStack)).andReturn(true);

        try {
            mockRedInventory.removeResources(oneOreStack);
            EasyMock.expectLastCall();
            mockRedInventory.removeResources(oneGrainStack);
            EasyMock.expectLastCall();
            mockRedInventory.removeResources(oneWoolStack);
            EasyMock.expectLastCall();
            mockBank.addResources(oneOreStack);
            EasyMock.expectLastCall();
            mockBank.addResources(oneGrainStack);
            EasyMock.expectLastCall();
            mockBank.addResources(oneWoolStack);
            EasyMock.expectLastCall();
        }
        catch (NotEnoughInventoryException e){
            System.out.println(e.getMessage());
        }

        EasyMock.expect(mockBank.drawDevelopment()).andReturn(DevelopmentType.YEAR_OF_PLENTY);
        mockRedInventory.addDevelopment(DevelopmentType.YEAR_OF_PLENTY);
        EasyMock.expectLastCall();
        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        testPurchaseHelper.buyDevelopment(Color.RED);

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank);
    }
}
