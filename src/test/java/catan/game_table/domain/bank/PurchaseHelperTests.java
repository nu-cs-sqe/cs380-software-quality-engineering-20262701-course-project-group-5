package catan.game_table.domain.bank;

import catan.game_table.domain.Color;
import catan.game_table.domain.ScoreTracker;
import catan.game_table.domain.board.Location;
import catan.game_table.domain.board.PlacementHelper;
import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.exception.InvalidPlacementException;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.piece.City;
import catan.game_table.domain.piece.PieceData;
import catan.game_table.domain.piece.PieceType;
import catan.game_table.domain.piece.Road;
import catan.game_table.domain.piece.Robber;
import catan.game_table.domain.piece.Settlement;
import catan.game_table.domain.player.PlayerInventory;
import catan.game_table.domain.resource.*;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PurchaseHelperTests {
    // BuyDevelopment tests

    @Test
    public void BuyDevelopment_RedBuysDevelopment_RedHasRequiredResources_AndBlueHasRequiredResources_RedGetsDevelopmentCard() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        PlayerInventory mockBlueInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory, Color.BLUE, mockBlueInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        // We use real ResourceStacks because cost is fixed and not passed in, so we have to check for these real ResourceStack types specifically.
        // We can't use the mocked classes because the implementation doesn't use them.
        // None of their methods are used because our mock inventories don't actually use them. They're just used as data objects
        // And we are already assuming that the size related methods of ResourceStack are working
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

            EasyMock.expect(mockBank.drawDevelopment()).andReturn(DevelopmentType.YEAR_OF_PLENTY);
        }
        catch (NotEnoughInventoryException e){
            System.out.println(e.getMessage());
        }

        mockRedInventory.addDevelopment(DevelopmentType.YEAR_OF_PLENTY);
        EasyMock.expectLastCall();
        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        try {
            testPurchaseHelper.buyDevelopment(Color.RED);
        }
        catch (NotEnoughInventoryException e) {
            System.out.println("Test purchase failed with NotEnoughInventoryException");
        }

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank);
    }

    @Test
    public void BuyDevelopment_RedBuysDevelopment_RedHasOneGrainOneWoolOneBrick_RedHasNotEnoughOre_ThrowsNotEnoughInventoryException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        PlayerInventory mockBlueInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory, Color.BLUE, mockBlueInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        OreResourceStack oneOreStack = new OreResourceStack(1);

        EasyMock.expect(mockBank.hasDevelopmentsRemaining()).andReturn(true);

        EasyMock.expect(mockRedInventory.hasResources(oneOreStack)).andReturn(false);
        //Ore is checked first, so when it fails the other two don't get checked

        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        String expectedPurchaseHelperErrorMessage = Color.RED.name()
                + " player attempted to buy a development card, but doesn't have the necessary resources";

        NotEnoughInventoryException buyDevelopmentException = assertThrows(
                NotEnoughInventoryException.class, () -> testPurchaseHelper.buyDevelopment(Color.RED));

        assertEquals(expectedPurchaseHelperErrorMessage, buyDevelopmentException.getMessage());

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank);
    }

    @Test
    public void BuyDevelopment_RedBuysDevelopment_BankHasNoDevelopments_ThrowsNotEnoughInventoryException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        PlayerInventory mockBlueInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory, Color.BLUE, mockBlueInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        EasyMock.expect(mockBank.hasDevelopmentsRemaining()).andReturn(false);

        EasyMock.replay(mockRedInventory, mockBlueInventory, mockBank);

        String expectedPurchaseHelperErrorMessage = Color.RED.name()
                + " player attempted to buy a development card, but bank has no developments remaining";

        NotEnoughInventoryException buyDevelopmentException = assertThrows(
                NotEnoughInventoryException.class, () -> testPurchaseHelper.buyDevelopment(Color.RED));

        assertEquals(expectedPurchaseHelperErrorMessage, buyDevelopmentException.getMessage());

        EasyMock.verify(mockRedInventory, mockBlueInventory, mockBank);
    }

    // Build tests

    @Test
    public void Build_RoadHasValidSpot_PaysRoadCostAndRemovesRoadFromInventory() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        BrickResourceStack oneBrickStack = new BrickResourceStack(1);
        LumberResourceStack oneLumberStack = new LumberResourceStack(1);

        // Like the previous ResourceStacks, in this case the road is only used as a data class
        Road redRoad = new Road(new PieceData(Color.RED, PieceType.ROAD));

        Location mockLocation = EasyMock.createMock(Location.class);

        EasyMock.expect(mockRedInventory.hasResources(oneBrickStack)).andReturn(true);
        EasyMock.expect(mockRedInventory.hasResources(oneLumberStack)).andReturn(true);

        EasyMock.expect(mockRedInventory.hasPiece(redRoad)).andReturn(true);

        try {
            mockPlacementHelper.getAndCacheValidSpots(redRoad);
            EasyMock.expectLastCall().andReturn(Set.of(mockLocation));

            mockRedInventory.removeResources(oneBrickStack);
            EasyMock.expectLastCall();
            mockRedInventory.removeResources(oneLumberStack);
            EasyMock.expectLastCall();
            mockBank.addResources(oneBrickStack);
            EasyMock.expectLastCall();
            mockBank.addResources(oneLumberStack);
            EasyMock.expectLastCall();
        }
        catch (NotEnoughInventoryException e){
            System.out.println(e.getMessage());
        }

        mockRedInventory.removePiece(redRoad);
        EasyMock.expectLastCall();

        EasyMock.replay(mockRedInventory, mockPlacementHelper, mockBank);

        try {
            testPurchaseHelper.build(Color.RED, redRoad, mockLocation);
        }
        catch (NotEnoughInventoryException | InvalidPlacementException e){
            System.out.println("Test purchase failed with exception" + e.getClass().getSimpleName());
        }

        EasyMock.verify(mockRedInventory, mockPlacementHelper, mockBank);
    }

    @Test
    public void Build_CityHasValidSpot_PaysCityCostAndRemovesCityFromInventory() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        GrainResourceStack twoGrainStack = new GrainResourceStack(2);
        OreResourceStack threeOreStack = new OreResourceStack(3);

        BankResourceDistributor mockBankResourceDistributor = EasyMock.createMock(BankResourceDistributor.class);
        ScoreTracker mockScoreTracker = EasyMock.createMock(ScoreTracker.class);
        City redCity = new City(new PieceData(Color.RED, PieceType.CITY), mockBankResourceDistributor, mockScoreTracker);

        Location mockLocation = EasyMock.createMock(Location.class);

        EasyMock.expect(mockRedInventory.hasResources(twoGrainStack)).andReturn(true);
        EasyMock.expect(mockRedInventory.hasResources(threeOreStack)).andReturn(true);

        EasyMock.expect(mockRedInventory.hasPiece(redCity)).andReturn(true);

        try {
            mockPlacementHelper.getAndCacheValidSpots(redCity);
            EasyMock.expectLastCall().andReturn(Set.of(mockLocation));

            mockRedInventory.removeResources(twoGrainStack);
            EasyMock.expectLastCall();
            mockRedInventory.removeResources(threeOreStack);
            EasyMock.expectLastCall();
            mockBank.addResources(twoGrainStack);
            EasyMock.expectLastCall();
            mockBank.addResources(threeOreStack);
            EasyMock.expectLastCall();
        }
        catch (NotEnoughInventoryException e){
            System.out.println(e.getMessage());
        }

        mockRedInventory.removePiece(redCity);
        EasyMock.expectLastCall();

        EasyMock.replay(mockRedInventory, mockPlacementHelper, mockBank);

        try {
            testPurchaseHelper.build(Color.RED, redCity, mockLocation);
        }
        catch (NotEnoughInventoryException | InvalidPlacementException e){
            System.out.println("Test purchase failed with exception" + e.getClass().getSimpleName());
        }

        EasyMock.verify(mockRedInventory, mockPlacementHelper, mockBank);
    }

    @Test
    public void Build_SettlementHasValidSpot_PaysCostAndRemovesSettlementFromInventory()
            throws NotEnoughInventoryException, InvalidPlacementException {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Bank mockBank = EasyMock.createMock(Bank.class);
        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);
        PurchaseHelper purchaseHelper = new PurchaseHelper(mockBank, Map.of(Color.RED, mockRedInventory), mockPlacementHelper);
        Location mockLocation = EasyMock.createMock(Location.class);
        BankResourceDistributor mockDistributor = EasyMock.createMock(BankResourceDistributor.class);
        ScoreTracker mockScoreTracker = EasyMock.createMock(ScoreTracker.class);
        Settlement settlement = new Settlement(new PieceData(Color.RED, PieceType.SETTLEMENT), mockDistributor, mockScoreTracker);
        // uses real stacks to match arguments
        List<ResourceStack> settlementCost = List.of(
                new BrickResourceStack(1), new LumberResourceStack(1), new GrainResourceStack(1), new WoolResourceStack(1));

        EasyMock.expect(mockRedInventory.hasPiece(settlement)).andReturn(true);
        EasyMock.expect(mockPlacementHelper.getAndCacheValidSpots(settlement)).andReturn(Set.of(mockLocation));
        for (ResourceStack cost : settlementCost) {
            EasyMock.expect(mockRedInventory.hasResources(cost)).andReturn(true);
            mockRedInventory.removeResources(cost);
            mockBank.addResources(cost);
        }
        mockRedInventory.removePiece(settlement);
        EasyMock.replay(mockRedInventory, mockBank, mockPlacementHelper);

        purchaseHelper.build(Color.RED, settlement, mockLocation);

        EasyMock.verify(mockRedInventory, mockBank, mockPlacementHelper);
    }

    @Test
    public void Build_UnsupportedPieceInInventory_ThrowsIllegalArgumentException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Bank mockBank = EasyMock.createMock(Bank.class);
        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);
        PurchaseHelper purchaseHelper = new PurchaseHelper(mockBank, Map.of(Color.RED, mockRedInventory), mockPlacementHelper);
        Location mockLocation = EasyMock.createMock(Location.class);
        Robber mockRobber = EasyMock.createMock(Robber.class);

        EasyMock.expect(mockRedInventory.hasPiece(mockRobber)).andReturn(true);
        EasyMock.replay(mockRedInventory, mockBank, mockPlacementHelper, mockRobber);

        assertThrows(IllegalArgumentException.class, () -> purchaseHelper.build(Color.RED, mockRobber, mockLocation));

        EasyMock.verify(mockRedInventory, mockBank, mockPlacementHelper, mockRobber);
    }

    @Test
    public void Build_RedBuildsACity_RedHasTwoOre_AndTwoGrain_RedHasAvailableCity_BuildsAtLegalLocation_ThrowsNotEnoughInventoryException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        GrainResourceStack twoGrainStack = new GrainResourceStack(2);
        OreResourceStack threeOreStack = new OreResourceStack(3);

        BankResourceDistributor mockBankResourceDistributor = EasyMock.createMock(BankResourceDistributor.class);
        ScoreTracker mockScoreTracker = EasyMock.createMock(ScoreTracker.class);
        City redCity = new City(new PieceData(Color.RED, PieceType.CITY), mockBankResourceDistributor, mockScoreTracker);

        Location mockLocation = EasyMock.createMock(Location.class);

        EasyMock.expect(mockRedInventory.hasResources(twoGrainStack)).andReturn(true);
        EasyMock.expect(mockRedInventory.hasResources(threeOreStack)).andReturn(false);

        EasyMock.expect(mockRedInventory.hasPiece(redCity)).andReturn(true);

        EasyMock.replay(mockRedInventory);

        String expectedErrorMessage = Color.RED.name() + " tried to buy a " + redCity.getClass().getSimpleName()
                + ", but didn't have the required resources";

        NotEnoughInventoryException buildException = assertThrows(
                NotEnoughInventoryException.class, () -> testPurchaseHelper.build(Color.RED, redCity, mockLocation));

        assertEquals(expectedErrorMessage, buildException.getMessage());

        EasyMock.verify(mockRedInventory);
    }

    @Test
    public void Build_RedBuildsARoad_RedHasOneBrick_AndOneLumber_RedHasAvailableRoad_BuildsAtIllegalEdge_ThrowsInvalidPlacementException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        BrickResourceStack oneBrickStack = new BrickResourceStack(1);
        LumberResourceStack oneLumberStack = new LumberResourceStack(1);

        // Like the previous ResourceStacks, in this case the road is only used as a data class
        Road redRoad = new Road(new PieceData(Color.RED, PieceType.ROAD));

        Location mockLocation = EasyMock.createMock(Location.class);

        EasyMock.expect(mockRedInventory.hasResources(oneBrickStack)).andReturn(true);
        EasyMock.expect(mockRedInventory.hasResources(oneLumberStack)).andReturn(true);

        EasyMock.expect(mockRedInventory.hasPiece(redRoad)).andReturn(true);

        mockPlacementHelper.getAndCacheValidSpots(redRoad);
        EasyMock.expectLastCall().andReturn(Set.of());

        EasyMock.replay(mockRedInventory, mockPlacementHelper);

        String expectedErrorMessage = Color.RED.name() + " tried to place a " + redRoad.getClass().getSimpleName() + " in an invalid location";

        InvalidPlacementException buildException = assertThrows(
                InvalidPlacementException.class, () -> testPurchaseHelper.build(Color.RED, redRoad, mockLocation));

        assertEquals(expectedErrorMessage, buildException.getMessage());

        EasyMock.verify(mockRedInventory, mockPlacementHelper);
    }

    @Test
    public void Build_RedBuildsABlueRoad_RedHasOneBrick_AndOneLumber_BuildsAtLegalEdge_ThrowsNotEnoughInventoryException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        // Like the previous ResourceStacks, in this case the road is only used as a data class
        Road blueRoad = new Road(new PieceData(Color.BLUE, PieceType.ROAD));

        Location mockLocation = EasyMock.createMock(Location.class);

        EasyMock.expect(mockRedInventory.hasPiece(blueRoad)).andReturn(false);

        EasyMock.replay(mockRedInventory, mockPlacementHelper);

        String expectedErrorMessage = Color.RED.name() + " tried to buy a " + blueRoad.getClass().getSimpleName()
                + ", but doesn't have a matching piece";

        NotEnoughInventoryException buildException = assertThrows(
                NotEnoughInventoryException.class, () -> testPurchaseHelper.build(Color.RED, blueRoad, mockLocation));

        assertEquals(expectedErrorMessage, buildException.getMessage());

        EasyMock.verify(mockRedInventory);
    }

    @Test
    public void Build_RedBuildsABlueRoad_RedHasOneBrick_AndOneLumber_BuildsAtLegalEdge_ThrowsInvalidPlacementException() {
        PlayerInventory mockRedInventory = EasyMock.createMock(PlayerInventory.class);
        Map<Color, PlayerInventory> mockPlayerInventories = Map.of(Color.RED, mockRedInventory);

        Bank mockBank = EasyMock.createMock(Bank.class);

        PlacementHelper mockPlacementHelper = EasyMock.createMock(PlacementHelper.class);

        PurchaseHelper testPurchaseHelper = new PurchaseHelper(mockBank, mockPlayerInventories, mockPlacementHelper);

        // Like the previous ResourceStacks, in this case the road is only used as a data class
        Road redRoad = new Road(new PieceData(Color.RED, PieceType.ROAD));

        Location mockLocation = EasyMock.createMock(Location.class);

        EasyMock.expect(mockRedInventory.hasPiece(redRoad)).andReturn(false);

        EasyMock.replay(mockRedInventory, mockPlacementHelper);

        String expectedErrorMessage = Color.RED.name() + " tried to buy a " + redRoad.getClass().getSimpleName()
                + ", but doesn't have a matching piece";

        NotEnoughInventoryException buildException = assertThrows(
                NotEnoughInventoryException.class, () -> testPurchaseHelper.build(Color.RED, redRoad, mockLocation));

        assertEquals(expectedErrorMessage, buildException.getMessage());

        EasyMock.verify(mockRedInventory);
    }
}
