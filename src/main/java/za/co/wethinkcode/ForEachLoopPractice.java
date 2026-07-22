package za.co.wethinkcode;

import java.util.List;
import java.util.ArrayList;

public class ForEachLoopPractice {

    // 1. Sum list of doubles
    public static double sumPrices(List<Double> prices) {
        double total = 0.0;
        // TODO: Write for-each loop over prices
        for (double price : prices){
            total += price;
        }
        return total;
    }

    // 2. Filter elements longer than minLength
    public static List<String> filterLongNames(List<String> names, int minLength) {
        List<String> result = new ArrayList<>();
        // TODO: Write for-each loop over names and add to result if length > minLength
        for (String name : names){
            if (name.length() > minLength){
                result.add(name);
            }
        }
        return result;
    }

    // 3. Count occurrences of a specific string
    public static int countOccurrences(List<String> categories, String targetCategory) {
        int count = 0;
        // TODO: Write for-each loop checking equality
        for (String cate : categories){
            if (cate.equalsIgnoreCase(targetCategory)){
                count +=1;
            }
        }
        return count;
    }

    // 4. Check if all numbers are positive (> 0)
    public static boolean areAllPositive(List<Integer> numbers) {
        if (numbers.isEmpty()) {return false;}
        // TODO: Write for-each loop returning false immediately if any number <= 0
        for (Integer number : numbers){
            if (number <= 0) {
                return false;
            }
        }
        return true;
    }

    // 5. Find longest word in a list (return empty string if list is empty)
    public static String findLongestWord(List<String> words) {
        String longest = "";
        // TODO: Write for-each loop comparing word lengths
        return longest;
    }

    // 6. Concatenate strings into a single sentence separated by spaces
    public static String joinWords(List<String> words) {
        StringBuilder sb = new StringBuilder();
        // TODO: Write for-each loop appending each word + space (trim at end)
        return sb.toString().trim();
    }

    // 7. Calculate average stock level
    public static double calculateAverageStock(List<Integer> stockLevels) {
        if (stockLevels == null || stockLevels.isEmpty()) return 0.0;
        int total = 0;
        // TODO: Write for-each loop summing stock levels
        return (double) total / stockLevels.size();
    }

    // 8. Transform strings to uppercase in new list
    public static List<String> convertToUppercase(List<String> items) {
        List<String> upperList = new ArrayList<>();
        // TODO: Write for-each loop adding item.toUpperCase() to upperList
        return upperList;
    }

    // 9. Count items starting with a specific letter (case-insensitive)
    public static int countStartingWith(List<String> items, char prefix) {
        int count = 0;
        // TODO: Write for-each loop checking lowerCase version of first char
        return count;
    }

    // 10. Accumulate threshold values: sum only numbers > threshold
    public static int sumAboveThreshold(List<Integer> values, int threshold) {
        int sum = 0;
        // TODO: Write for-each loop adding val if val > threshold
        return sum;
    }
}
