package catan.game_table.domain.resource;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ResourceStackTests {
    @Test
    public void Add_NearMaxStack_WithStackOfOne_ProducesMaxStack() {
        BrickResourceStack stackOfOne = new BrickResourceStack(1);
        BrickResourceStack stackOfNearMax = new BrickResourceStack(Integer.MAX_VALUE - 1);

        ResourceStack resultStack = stackOfNearMax.add(stackOfOne);

        int expectedSize = Integer.MAX_VALUE;

        assertEquals(new BrickResourceStack(expectedSize), resultStack);
    }

    @Test
    public void Add_EmptyStack_WithEmptyStack_ProducesEmptyStack() {
        LumberResourceStack firstStackOfEmpty = new LumberResourceStack(0);
        LumberResourceStack secondStackOfEmpty = new LumberResourceStack(0);

        ResourceStack resultStack = firstStackOfEmpty.add(secondStackOfEmpty);

        int expectedSize = 0;

        assertEquals(new LumberResourceStack(expectedSize), resultStack);
    }

    @Test
    public void Add_EmptyStackLumber_WithEmptyStackBrick_ThrowsIllegalArgumentException() {
        LumberResourceStack stackOfEmptyLumber = new LumberResourceStack(0);
        BrickResourceStack stackOfEmptyBrick = new BrickResourceStack(0);

        Exception thrownException = assertThrows(IllegalArgumentException.class, () -> stackOfEmptyLumber.add(stackOfEmptyBrick));

        assertTrue(thrownException.getMessage().contains("Incompatible ResourceStack types: LumberResourceStack and BrickResourceStack"));
    }

    @Test
    public void Add_StackOfOre_WithStackOfOre_ProducesStackOfOre() {
        OreResourceStack firstStackOfOre = new OreResourceStack(0);
        OreResourceStack secondStackOfOre = new OreResourceStack(0);

        ResourceStack resultStack = firstStackOfOre.add(secondStackOfOre);

        assertInstanceOf(OreResourceStack.class, resultStack);
    }

    @Test
    public void Add_StackOfGrain_WithStackOfGrain_ProducesStackOfGrain() {
        GrainResourceStack firstStackOfGrain = new GrainResourceStack(0);
        GrainResourceStack secondStackOfGrain = new GrainResourceStack(0);

        ResourceStack resultStack = firstStackOfGrain.add(secondStackOfGrain);

        assertInstanceOf(GrainResourceStack.class, resultStack);
    }

    @Test
    public void Add_StackOfWool_WithStackOfWool_ProducesStackOfWool() {
        WoolResourceStack firstStackOfWool = new WoolResourceStack(0);
        WoolResourceStack secondStackOfWool = new WoolResourceStack(0);

        ResourceStack resultStack = firstStackOfWool.add(secondStackOfWool);

        assertInstanceOf(WoolResourceStack.class, resultStack);
    }

    @Test
    public void AddInt_NearMaxStack_WithOne_ProducesMaxStack() {
        BrickResourceStack stackOfNearMax = new BrickResourceStack(Integer.MAX_VALUE - 1);

        int amountToAdd = 1;

        ResourceStack resultStack = stackOfNearMax.add(amountToAdd);

        int expectedSize = Integer.MAX_VALUE;

        assertEquals(new BrickResourceStack(expectedSize), resultStack);
    }

    @Test
    public void AddInt_EmptyStack_WithZero_ProducesEmptyStack() {
        LumberResourceStack stackOfEmpty = new LumberResourceStack(0);

        int amountToAdd = 0;

        ResourceStack resultStack = stackOfEmpty.add(amountToAdd);

        int expectedSize = 0;

        assertEquals(new LumberResourceStack(expectedSize), resultStack);
    }

    @Test
    public void AddInt_StackOfOre_AnAmount_ProducesStackOfOre() {
        OreResourceStack stackOfOre = new OreResourceStack(0);

        int amountToAdd = 0;

        ResourceStack resultStack = stackOfOre.add(amountToAdd);

        assertInstanceOf(OreResourceStack.class, resultStack);
    }

    @Test
    public void AddInt_StackOfGrain_AnAmount_ProducesStackOfGrain() {
        GrainResourceStack stackOfGrain = new GrainResourceStack(0);

        int amountToAdd = 0;

        ResourceStack resultStack = stackOfGrain.add(amountToAdd);

        assertInstanceOf(GrainResourceStack.class, resultStack);
    }

    @Test
    public void AddInt_StackOfWool_WithAnAmount_ProducesStackOfWool() {
        WoolResourceStack stackOfWool = new WoolResourceStack(0);

        int amountToAdd = 0;

        ResourceStack resultStack = stackOfWool.add(amountToAdd);

        assertInstanceOf(WoolResourceStack.class, resultStack);
    }

    @Test
    public void Subtract_MaxStack_WithStackOfOne_ProducesMaxMinusOneStack() {
        BrickResourceStack stackOfMax = new BrickResourceStack(Integer.MAX_VALUE);
        BrickResourceStack stackOfOne = new BrickResourceStack(1);

        ResourceStack resultStack = stackOfMax.subtract(stackOfOne);

        int expectedSize = Integer.MAX_VALUE-1;

        assertEquals(new BrickResourceStack(expectedSize), resultStack);
    }

    @Test
    public void Subtract_StackOfOne_WithStackOfOne_ProducesEmptyStack() {
        LumberResourceStack firstStackOfOne = new LumberResourceStack(1);
        LumberResourceStack secondStackOfOne = new LumberResourceStack(1);

        ResourceStack resultStack = firstStackOfOne.subtract(secondStackOfOne);

        int expectedSize = 0;

        assertEquals(new LumberResourceStack(expectedSize), resultStack);
    }

    @Test
    public void Subtract_StackOfMax_WithStackOfMax_ProducesEmptyStack() {
        OreResourceStack firstStackOfMax = new OreResourceStack(Integer.MAX_VALUE);
        OreResourceStack secondStackOfMax = new OreResourceStack(Integer.MAX_VALUE);

        ResourceStack resultStack = firstStackOfMax.subtract(secondStackOfMax);

        int expectedSize = 0;

        assertEquals(new OreResourceStack(expectedSize), resultStack);
    }

    @Test
    public void Subtract_EmptyStackLumber_WithEmptyStackBrick_ThrowsIllegalArgumentException() {
        LumberResourceStack stackOfEmptyLumber = new LumberResourceStack(0);
        BrickResourceStack stackOfEmptyBrick = new BrickResourceStack(0);

        Exception thrownException = assertThrows(IllegalArgumentException.class, () -> stackOfEmptyLumber.subtract(stackOfEmptyBrick));

        assertTrue(thrownException.getMessage().contains("Incompatible ResourceStack types: LumberResourceStack and BrickResourceStack"));
    }

    @Test
    public void Subtract_StackOfOne_WithStackOfEmpty_ProducesStackOfOne() {
        GrainResourceStack stackOfOneGrain = new GrainResourceStack(1);
        GrainResourceStack stackOfEmptyGrain = new GrainResourceStack(0);

        ResourceStack resultStack = stackOfOneGrain.subtract(stackOfEmptyGrain);

        int expectedSize = 1;

        assertEquals(new GrainResourceStack(expectedSize), resultStack);
    }

    @Test
    public void Subtract_StackOfWool_WithStackOfWool_ProducesStackOfWool() {
        WoolResourceStack firstStackOfWool = new WoolResourceStack(0);
        WoolResourceStack secondStackOfWool = new WoolResourceStack(0);

        ResourceStack resultStack = firstStackOfWool.subtract(secondStackOfWool);

        assertInstanceOf(WoolResourceStack.class, resultStack);
    }

    @Test
    public void SubtractInt_MaxStack_WithOne_ProducesMaxMinusOneStack() {
        BrickResourceStack stackOfMax = new BrickResourceStack(Integer.MAX_VALUE);

        int amountToSubtract = 1;

        ResourceStack resultStack = stackOfMax.subtract(amountToSubtract);

        int expectedSize = Integer.MAX_VALUE-1;

        assertEquals(new BrickResourceStack(expectedSize), resultStack);
    }

    @Test
    public void SubtractInt_StackOfOne_WithOne_ProducesEmptyStack() {
        LumberResourceStack stackOfOne = new LumberResourceStack(1);

        int amountToSubtract = 1;

        ResourceStack resultStack = stackOfOne.subtract(amountToSubtract);

        int expectedSize = 0;

        assertEquals(new LumberResourceStack(expectedSize), resultStack);
    }

    @Test
    public void SubtractInt_StackOfMax_WithStackOfMax_ProducesEmptyStack() {
        OreResourceStack firstStackOfMax = new OreResourceStack(Integer.MAX_VALUE);

        int amountToSubtract = Integer.MAX_VALUE;

        ResourceStack resultStack = firstStackOfMax.subtract(amountToSubtract);

        int expectedSize = 0;

        assertEquals(new OreResourceStack(expectedSize), resultStack);
    }

    @Test
    public void SubtractInt_StackOfOne_WithStackOfEmpty_ProducesStackOfOne() {
        GrainResourceStack stackOfOne = new GrainResourceStack(1);

        int amountToSubtract = 0;

        ResourceStack resultStack = stackOfOne.subtract(amountToSubtract);

        int expectedSize = 1;

        assertEquals(new GrainResourceStack(expectedSize), resultStack);
    }

    @Test
    public void SubtractInt_StackOfWool_WithStackOfWool_ProducesStackOfWool() {
        WoolResourceStack stackOfWool = new WoolResourceStack(0);

        int amountToSubtract = 0;

        ResourceStack resultStack = stackOfWool.subtract(amountToSubtract);

        assertInstanceOf(WoolResourceStack.class, resultStack);
    }

    @Test
    public void Equals_StackOfOne_WithStackOfOne_ReturnsTrue() {
        BrickResourceStack firstStackOfOne = new BrickResourceStack(1);
        BrickResourceStack secondStackOfOne = new BrickResourceStack(1);

        assertTrue(firstStackOfOne.equals(secondStackOfOne));
    }

    @Test
    public void Equals_StackOfOne_WithStackOfTwo_ReturnsFalse() {
        BrickResourceStack stackOfOne = new BrickResourceStack(1);
        BrickResourceStack stackOfTwo = new BrickResourceStack(2);

        assertFalse(stackOfOne.equals(stackOfTwo));
    }

    @Test
    public void Equals_StackOfOneLumber_WithStackOfOneBrick_ReturnsFalse() {
        LumberResourceStack stackOfOneLumber = new LumberResourceStack(1);
        BrickResourceStack stackOfOneBrick = new BrickResourceStack(1);

        assertFalse(stackOfOneLumber.equals(stackOfOneBrick));
    }

    @Test
    public void Equals_StackOfOneBrick_WithStackOfOneLumber_ReturnsFalse() {
        BrickResourceStack stackOfOneBrick = new BrickResourceStack(1);
        LumberResourceStack stackOfOneLumber = new LumberResourceStack(1);

        assertFalse(stackOfOneBrick.equals(stackOfOneLumber));
    }

    @Test
    public void Equals_StackOfOne_WithThis_ReturnsTrue() {
        BrickResourceStack firstStackOfOne = new BrickResourceStack(1);

        assertTrue(firstStackOfOne.equals(firstStackOfOne));
    }

    @Test
    public void Hash_StackOfOne_WithStackOfOne_ProducesSameHashCode() {
        BrickResourceStack firstStackOfOne = new BrickResourceStack(1);
        BrickResourceStack secondStackOfOne = new BrickResourceStack(1);

        int firstHash = firstStackOfOne.hashCode();
        int secondHash = secondStackOfOne.hashCode();

        assertEquals(firstHash, secondHash);
    }

    @Test
    public void Hash_EmptyStack_WithStackOfOne_ProducesDifferentHashCode() {
        BrickResourceStack stackOfEmpty = new BrickResourceStack(0);
        BrickResourceStack stackOfOne = new BrickResourceStack(1);

        int firstHash = stackOfEmpty.hashCode();
        int secondHash = stackOfOne.hashCode();

        assertNotEquals(firstHash, secondHash);
    }

    @Test
    public void GetSize_StackOfOne_ReturnsOne() {
        BrickResourceStack stackOfOne = new BrickResourceStack(1);

        int actual = stackOfOne.getSize();

        int expected = 1;

        assertEquals(expected, actual);
    }
}
