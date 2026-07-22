package za.co.wethinkcode;

import java.util.List;

public class StandardLoopPractice {

    // 1. Calculate sum of array elements using index
    public static int sumArray(int[] numbers) {
        int sum = 0;
        // TODO: Write standard for-loop using index `i`
        return sum;
    }

    // 2. Count even numbers using index step/check
    public static int countEvens(int[] numbers) {
        int count = 0;
        // TODO: Write standard for-loop
        return count;
    }

    // 3. Find index of first match (return -1 if not found)
    public static int findIndex(String[] items, String target) {
        // TODO: Write standard for-loop returning index when item equals target
        return -1;
    }

    // 4. Reverse an array in-place using index swapping
    public static void reverseArray(int[] numbers) {
        // TODO: Write standard for-loop up to half length: swapping numbers[i] and numbers[length - 1 - i]
    }

    // 5. Build countdown string e.g. "5, 4, 3, 2, 1, Launch!"
    public static String buildCountdown(int start) {
        StringBuilder sb = new StringBuilder();
        // TODO: Write standard decrementing for-loop: for (int i = start; i > 0; i--)
        // Append "i, " then append "Launch!" at the end
        return sb.toString();
    }

    // 6. Multiply element values by their index: result[i] = arr[i] * i
    public static int[] multiplyByPosition(int[] numbers) {
        int[] result = new int[numbers.length];
        // TODO: Write standard for-loop
        return result;
    }

    // 7. Find maximum value and return its index (return -1 if empty array)
    public static int indexOfMax(double[] values) {
        if (values == null || values.length == 0) return -1;
        int maxIndex = 0;
        // TODO: Write standard for-loop starting at index 1 to find index of max value
        return maxIndex;
    }

    // 8. Swap adjacent pairs in array: [1, 2, 3, 4] -> [2, 1, 4, 3]
    public static void swapAdjacentPairs(int[] numbers) {
        // TODO: Write standard for-loop stepping by 2: i += 2
    }

    // 9. Compare corresponding elements of two equal-length arrays
    public static int countMatchingIndices(String[] arr1, String[] arr2) {
        int matches = 0;
        // TODO: Write standard for-loop checking if arr1[i].equals(arr2[i])
        return matches;
    }

    // 10. Print pattern / repeat item by count using index bounds
    public static String repeatWord(String word, int times) {
        StringBuilder sb = new StringBuilder();
        // TODO: Write standard for-loop running `times` iterations appending word
        return sb.toString();
    }
}
