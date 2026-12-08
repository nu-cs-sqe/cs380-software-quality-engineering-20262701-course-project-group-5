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

import static org.junit.jupiter.api.Assertions.*;

public class BankTests {
    //addResources tests

    final List<Development> emptyDevelopmentList = new ArrayList<>();

    @Test
    public void AddResources_OneOre_WithFourWool_HasOneOre() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).addMockedMethod("add", ResourceStack.class).createMock();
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
    public void AddResources_TwoWool_WithSeventeenWool_WithFourOre_HasOneOre() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(4).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(17).addMockedMethod("add", ResourceStack.class).createMock();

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
    public void HasResources_TwoOre_AndFourWool_CheckForTwoOre_ReturnsTrue() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        OreResourceStack mockCheckStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        assertTrue(testBank.hasResources(mockCheckStack));
    }

    @Test
    public void HasResources_ThreeBrick_AndFourWool_CheckForTwoBrick_ReturnsTrue() {
        BrickResourceStack mockStartingOreStack = EasyMock.createMockBuilder(BrickResourceStack.class).withConstructor(3).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        BrickResourceStack mockCheckStack = EasyMock.createMockBuilder(BrickResourceStack.class).withConstructor(2).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        assertTrue(testBank.hasResources(mockCheckStack));
    }

    @Test
    public void HasResources_OneOre_AndFourWool_CheckForTwoOre_ReturnsFalse() {
        OreResourceStack mockStartingOreStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(1).createMock();
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        OreResourceStack mockCheckStack = EasyMock.createMockBuilder(OreResourceStack.class).withConstructor(2).createMock();

        Bank testBank = new Bank(List.of(mockStartingOreStack, mockStartingWoolStack), emptyDevelopmentList);

        assertFalse(testBank.hasResources(mockCheckStack));
    }

    @Test
    public void HasResources_NoGrain_AndFourWool_CheckForOneGrain_ReturnsFalse() {
        WoolResourceStack mockStartingWoolStack = EasyMock.createMockBuilder(WoolResourceStack.class).withConstructor(4).createMock();

        GrainResourceStack mockCheckStack = EasyMock.createMockBuilder(GrainResourceStack.class).withConstructor(1).createMock();

        Bank testBank = new Bank(List.of(mockStartingWoolStack), emptyDevelopmentList);

        assertFalse(testBank.hasResources(mockCheckStack));
    }
}
