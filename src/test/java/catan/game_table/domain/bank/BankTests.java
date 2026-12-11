package catan.game_table.domain.bank;

import catan.game_table.domain.development.DevelopmentType;
import catan.game_table.domain.exception.NotEnoughInventoryException;
import catan.game_table.domain.resource.ResourceStack;
import catan.game_table.domain.resource.BrickResourceStack;
import catan.game_table.domain.resource.GrainResourceStack;
import catan.game_table.domain.resource.OreResourceStack;
import catan.game_table.domain.resource.WoolResourceStack;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BankTests {
    //addResources tests

    final List<DevelopmentType> emptyDevelopmentList = new ArrayList<>();

    @Test
    public void AddResources_AddOneOre_StartsWithFourWool_HasOneOre() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class)
                .withConstructor(1)
                .addMockedMethod("add", ResourceStack.class)
                .createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        OreResourceStack mockAddendStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();
        OreResourceStack mockSumStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();

        EasyMock.expect(mockStartingOreStack.add(mockAddendStack)).andReturn(mockSumStack);

        EasyMock.replay(mockStartingOreStack, mockStartingWoolStack, mockAddendStack, mockSumStack);

        testBank.addResources(mockAddendStack);

        int expectedWoolCount = 4;
        int expectedOreCount = 1;

        assertEquals(expectedWoolCount, testBank.getResourceCount(mockStartingWoolStack.getClass()));
        assertEquals(expectedOreCount, testBank.getResourceCount(mockSumStack.getClass()));

        EasyMock.verify(mockStartingOreStack, mockStartingWoolStack, mockAddendStack, mockSumStack);
    }

    @Test
    public void AddResources_AddTwoWool_StartsWithSeventeenWool_StartsWithFourOre_HasNinteenWool() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(4).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class)
                .withConstructor(17)
                .addMockedMethod("add", ResourceStack.class)
                .createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        WoolResourceStack mockAddendStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(2).createMock();
        WoolResourceStack mockSumStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(19).createMock();

        EasyMock.expect(mockStartingWoolStack.add(mockAddendStack)).andReturn(mockSumStack);

        EasyMock.replay(mockStartingOreStack, mockStartingWoolStack, mockAddendStack, mockSumStack);

        testBank.addResources(mockAddendStack);

        int expectedWoolCount = 19;
        int expectedOreCount = 4;

        assertEquals(expectedWoolCount, testBank.getResourceCount(mockSumStack.getClass()));
        assertEquals(expectedOreCount, testBank.getResourceCount(mockStartingOreStack.getClass()));

        EasyMock.verify(mockStartingOreStack, mockStartingWoolStack, mockAddendStack, mockSumStack);
    }

    //HasResources tests

    @Test
    public void HasResources_TwoOre_FourWool_CheckForTwoOre_ReturnsTrue() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        OreResourceStack mockCheckOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();

        assertTrue(testBank.hasResources(mockCheckOreStack));
    }

    @Test
    public void HasResources_ThreeBrick_FourWool_CheckForTwoBrick_ReturnsTrue() {
        BrickResourceStack mockStartingBrickStack = EasyMock.createMockBuilder(BrickResourceStack.class).withConstructor(3).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingBrickStack, mockStartingWoolStack), emptyDevelopmentList);

        BrickResourceStack mockCheckBrickStack = EasyMock.createMockBuilder(BrickResourceStack.class).withConstructor(2).createMock();

        assertTrue(testBank.hasResources(mockCheckBrickStack));
    }

    @Test
    public void HasResources_OneOre_FourWool_CheckForTwoOre_ReturnsFalse() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        OreResourceStack mockCheckOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();

        assertFalse(testBank.hasResources(mockCheckOreStack));
    }

    @Test
    public void HasResources_NoGrain_AndFourWool_CheckForOneGrain_ReturnsFalse() {
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingWoolStack), emptyDevelopmentList);

        GrainResourceStack mockCheckGrainStack = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();

        assertFalse(testBank.hasResources(mockCheckGrainStack));
    }

    // RemoveResources tests

    @Test
    public void RemoveResources_RemoveTwoOre_StartsWithTwoOre_StartsWithFourWool_HasNoOre() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class)
                .withConstructor(2)
                .addMockedMethod("subtract", ResourceStack.class)
                .createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        OreResourceStack mockSubtrahendStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();
        OreResourceStack mockDifferenceStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(0).createMock();

        EasyMock.expect(mockStartingOreStack.subtract(mockSubtrahendStack)).andReturn(mockDifferenceStack);
        EasyMock.replay(mockStartingOreStack);

        removeResourcesAndHandleException(testBank, mockSubtrahendStack);

        int expectedWoolCount = 4;
        int expectedOreCount = 0;

        assertEquals(expectedOreCount, testBank.getResourceCount(mockDifferenceStack.getClass()));
        assertEquals(expectedWoolCount, testBank.getResourceCount(mockStartingWoolStack.getClass()));

        EasyMock.verify(mockStartingOreStack);
    }

    @Test
    public void RemoveResources_RemoveTwoBrick_StartsWithThreeBrick_StartsWithFourWool_HasOneBrick() {
        BrickResourceStack mockStartingBrickStack = EasyMock.createMockBuilder(BrickResourceStack.class)
                .withConstructor(3)
                .addMockedMethod("subtract", ResourceStack.class)
                .createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingBrickStack, mockStartingWoolStack), emptyDevelopmentList);

        BrickResourceStack mockSubtrahendStack = EasyMock.createMockBuilder(BrickResourceStack.class).withConstructor(2).createMock();
        BrickResourceStack mockDifferenceStack = EasyMock.createMockBuilder(BrickResourceStack.class).withConstructor(1).createMock();

        EasyMock.expect(mockStartingBrickStack.subtract(mockSubtrahendStack)).andReturn(mockDifferenceStack);
        EasyMock.replay(mockStartingBrickStack);

        removeResourcesAndHandleException(testBank, mockSubtrahendStack);

        int expectedWoolCount = 4;
        int expectedBrickCount = 1;

        assertEquals(expectedBrickCount, testBank.getResourceCount(mockDifferenceStack.getClass()));
        assertEquals(expectedWoolCount, testBank.getResourceCount(mockStartingWoolStack.getClass()));

        EasyMock.verify(mockStartingBrickStack);
    }

    @Test
    public void RemoveResources_RemoveTwoOre_StartsWithOneOre_StartsWithFourWool_ThrowsNotEnoughInventoryException() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        OreResourceStack mockSubtrahendStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();

        String expectedErrorMessage = "Attempted to remove " + mockSubtrahendStack.getSize()
                + " of type " + mockSubtrahendStack.getClass().getSimpleName();

        NotEnoughInventoryException bankException = assertThrows(
                NotEnoughInventoryException.class, () -> testBank.removeResources(mockSubtrahendStack));

        assertEquals(expectedErrorMessage, bankException.getMessage());
    }

    @Test
    public void RemoveResources_RemoveOneGrain_StartsWithFourWool_ThrowsNotEnoughInventoryException() {
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        GrainResourceStack mockSubtrahendStack = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();

        Bank testBank = new Bank(List.of(mockStartingWoolStack), emptyDevelopmentList);

        String expectedErrorMessage = "Attempted to remove " + mockSubtrahendStack.getSize()
                + " of type " + mockSubtrahendStack.getClass().getSimpleName();

        NotEnoughInventoryException bankException = assertThrows(
                NotEnoughInventoryException.class, () -> testBank.removeResources(mockSubtrahendStack));

        assertEquals(expectedErrorMessage, bankException.getMessage());
    }

    private void removeResourcesAndHandleException(Bank bank, ResourceStack stackToRemove) {
        try {
            bank.removeResources(stackToRemove);
        }
        catch (NotEnoughInventoryException e) {
            System.out.println(e.getMessage());
        }
    }

    // DrawDevelopment tests

    @Test
    public void DrawDevelopment_StartsWithKnightOnTop_AndVictoryPointNext_ReturnsKnight_ThenReturnsVictoryPoint() {
        List<DevelopmentType> startingDevelopments = List.of(DevelopmentType.MONOPOLY, DevelopmentType.VICTORY_POINT);

        Bank testBank = new Bank(new ArrayList<ResourceStack>(), startingDevelopments);

        int startingDevelopmentCount = 2;
        assertTrue(testBank.hasDevelopmentsRemaining());
        assertEquals(startingDevelopmentCount, testBank.getDevelopmentCount());

        DevelopmentType firstDevelopmentCard = DevelopmentType.MONOPOLY;
        assertEquals(firstDevelopmentCard, drawDevelopmentAndHandleException(testBank));
        int developmentCountAfterOneDraw = 1;
        assertTrue(testBank.hasDevelopmentsRemaining());
        assertEquals(developmentCountAfterOneDraw, testBank.getDevelopmentCount());

        DevelopmentType secondDevelopmentCard = DevelopmentType.VICTORY_POINT;
        assertEquals(secondDevelopmentCard, drawDevelopmentAndHandleException(testBank));
        int developmentCountAfterTwoDraws = 0;
        assertFalse(testBank.hasDevelopmentsRemaining());
        assertEquals(developmentCountAfterTwoDraws, testBank.getDevelopmentCount());
    }

    @Test
    public void DrawDevelopment_StartsWithEmptyDevelopmentDeck_StartsWithFourWool_ThrowsNotEnoughInventoryException() {
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(1).createMock();

        Bank testBank = new Bank(List.of(mockStartingWoolStack), emptyDevelopmentList);

        int expectedStartingDevelpomentCount = 0;
        assertFalse(testBank.hasDevelopmentsRemaining());
        assertEquals(expectedStartingDevelpomentCount, testBank.getDevelopmentCount());

        String expectedErrorMessage = "Attempted to draw development card while bank has no developments in the deck";

        NotEnoughInventoryException bankException = assertThrows(NotEnoughInventoryException.class, () -> testBank.drawDevelopment());

        assertEquals(expectedErrorMessage, bankException.getMessage());
    }

    private DevelopmentType drawDevelopmentAndHandleException(Bank bank) {
        try{
            return bank.drawDevelopment();
        }
        catch (NotEnoughInventoryException e){
            System.out.println(e.getMessage());
            return DevelopmentType.VICTORY_POINT;
        }
    }
}
