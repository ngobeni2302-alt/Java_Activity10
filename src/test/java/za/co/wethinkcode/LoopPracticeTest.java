package za.co.wethinkcode;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class LoopPracticeTest {

    // --- STANDARD FOR LOOP TESTS ---

    @Test
    public void testStandardLoop1_SumArray() {
        assertEquals(15, StandardLoopPractice.sumArray(new int[]{1, 2, 3, 4, 5}));
    }

    @Test
    public void testStandardLoop2_CountEvens() {
        assertEquals(3, StandardLoopPractice.countEvens(new int[]{2, 5, 8, 9, 12}));
    }

    @Test
    public void testStandardLoop3_FindIndex() {
        String[] items = {"Laptop", "Mouse", "Keyboard", "Monitor"};
        assertEquals(2, StandardLoopPractice.findIndex(items, "Keyboard"));
        assertEquals(-1, StandardLoopPractice.findIndex(items, "Headphones"));
    }

    @Test
    public void testStandardLoop4_ReverseArray() {
        int[] nums = {1, 2, 3, 4, 5};
        StandardLoopPractice.reverseArray(nums);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, nums);
    }

    @Test
    public void testStandardLoop5_BuildCountdown() {
        assertEquals("5, 4, 3, 2, 1, Launch!", StandardLoopPractice.buildCountdown(5));
    }

    @Test
    public void testStandardLoop6_MultiplyByPosition() {
        int[] input = {10, 20, 30};
        assertArrayEquals(new int[]{0, 20, 60}, StandardLoopPractice.multiplyByPosition(input));
    }

    @Test
    public void testStandardLoop7_IndexOfMax() {
        double[] vals = {12.5, 99.4, 45.1, 88.0};
        assertEquals(1, StandardLoopPractice.indexOfMax(vals));
    }

    @Test
    public void testStandardLoop8_SwapAdjacentPairs() {
        int[] nums = {10, 20, 30, 40};
        StandardLoopPractice.swapAdjacentPairs(nums);
        assertArrayEquals(new int[]{20, 10, 40, 30}, nums);
    }

    @Test
    public void testStandardLoop9_CountMatchingIndices() {
        String[] arr1 = {"a", "b", "c", "d"};
        String[] arr2 = {"a", "x", "c", "z"};
        assertEquals(2, StandardLoopPractice.countMatchingIndices(arr1, arr2));
    }

    @Test
    public void testStandardLoop10_RepeatWord() {
        assertEquals("CodeCodeCode", StandardLoopPractice.repeatWord("Code", 3));
    }

    // --- FOR-EACH LOOP TESTS ---

    @Test
    public void testForEach1_SumPrices() {
        assertEquals(25.50, ForEachLoopPractice.sumPrices(List.of(10.0, 5.5, 10.0)), 0.001);
    }

    @Test
    public void testForEach2_FilterLongNames() {
        List<String> input = List.of("RAM", "Motherboard", "CPU", "GraphicsCard");
        assertEquals(List.of("Motherboard", "GraphicsCard"), ForEachLoopPractice.filterLongNames(input, 5));
    }

    @Test
    public void testForEach3_CountOccurrences() {
        List<String> list = List.of("Gaming", "Office", "Gaming", "Budget", "Gaming");
        assertEquals(3, ForEachLoopPractice.countOccurrences(list, "Gaming"));
    }

    @Test
    public void testForEach4_AreAllPositive() {
        assertTrue(ForEachLoopPractice.areAllPositive(List.of(5, 12, 100)));
        assertFalse(ForEachLoopPractice.areAllPositive(List.of(5, -1, 100)));
    }

    @Test
    public void testForEach5_FindLongestWord() {
        assertEquals("Processor", ForEachLoopPractice.findLongestWord(List.of("Mouse", "Processor", "Desk")));
    }

    @Test
    public void testForEach6_JoinWords() {
        assertEquals("We Think Code", ForEachLoopPractice.joinWords(List.of("We", "Think", "Code")));
    }

    @Test
    public void testForEach7_CalculateAverageStock() {
        assertEquals(20.0, ForEachLoopPractice.calculateAverageStock(List.of(10, 20, 30)), 0.001);
    }

    @Test
    public void testForEach8_ConvertToUppercase() {
        assertEquals(List.of("GPU", "SSD"), ForEachLoopPractice.convertToUppercase(List.of("gpu", "ssd")));
    }

    @Test
    public void testForEach9_CountStartingWith() {
        assertEquals(2, ForEachLoopPractice.countStartingWith(List.of("Apple", "adapter", "Cable", "Audio"), 'a'));
    }

    @Test
    public void testForEach10_SumAboveThreshold() {
        assertEquals(150, ForEachLoopPractice.sumAboveThreshold(List.of(50, 100, 20, 50), 40));
    }
}
