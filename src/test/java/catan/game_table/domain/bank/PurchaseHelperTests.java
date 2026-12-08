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

        OreResourceStack mockOneOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();
        GrainResourceStack mockOneGrainStack = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack mockOneWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        EasyMock.expect(mockRedInventory.removeResources(mockOneOreStack));
        EasyMock.expect(mockRedInventory.removeResources(mockOneGrainStack));
        EasyMock.expect(mockRedInventory.removeResources(mockOneWoolStack));

        EasyMock.expect(mockBank.drawDevelopment()).andReturn(DevelopmentType.YEAR_OF_PLENTY);
        EasyMock.expect(mockRedInventory.addDevelopment(DevelopmentType.YEAR_OF_PLENTY));
        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        testPurchaseHelper.buyDevelopment(Color.RED);

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank);
    }
}
