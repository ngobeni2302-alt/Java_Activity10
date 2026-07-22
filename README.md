Welcome to **Activity 10**! Loops are one of the core building blocks of programming. They allow your computer to repeat code hundreds or thousands of times in milliseconds without writing repetitive lines of code.

This activity contains **20 exercises** divided into two parts:
1. **10 Exercises** using **Standard `for` Loops** (index-based).
2. **10 Exercises** using **Enhanced `for-each` Loops** (element-based).

---

## 💡 Choosing the Right Loop

Imagine you have a row of locker boxes labeled with numbers starting from `0`.

### 1. Standard `for` Loop (Index-Based)
* Use when you need to know **where** an item is (its index `i`), go **backward**, **skip steps**, or **modify/swap** array positions.
* **Analogy:** *"Check locker slot #0, then locker slot #1, then locker slot #2..."*


for (int i = 0; i < items.length; i++) {
    System.out.println("Slot " + i + " holds: " + items[i]);
}

2. Enhanced for-each Loop (Element-Based)

    Use when you want to read every item sequentially from start to end and do not need index numbers.

    Analogy: "Hand me every item in the locker unit one by one so I can inspect it."

Java

for (String item : items) {
    System.out.println("Inspecting item: " + item);
}

🛠️ Step-by-Step Exercise Breakdown
🔹 Part 1: Standard for Loops (StandardLoopPractice.java)

All methods in this section use standard arrays (int[], String[], double[]) and require using an index counter variable like i.
Exercise 1: sumArray(int[] numbers)

    Goal: Calculate total sum of array elements.

    Approach: Initialize int sum = 0;. Loop i from 0 to numbers.length - 1, adding numbers[i] to sum. Return sum.

Exercise 2: countEvens(int[] numbers)

    Goal: Count how many numbers in the array are even.

    Approach: Inside loop, use modulus operator %. If numbers[i] % 2 == 0, increment counter.

Exercise 3: findIndex(String[] items, String target)

    Goal: Return index position of target. Return -1 if missing.

    Approach: Check items[i].equals(target). If true, return i; immediately. If loop finishes without match, return -1.

Exercise 4: reverseArray(int[] numbers)

    Goal: Reverse the array in-place without creating a new array.

    Approach: Loop up to mid-point (i < numbers.length / 2). Swap numbers[i] with numbers[numbers.length - 1 - i] using a temporary variable int temp.

Exercise 5: buildCountdown(int start)

    Goal: Build string starting from start down to 1, ending with "Launch!".

    Approach: Use a decrementing loop for (int i = start; i > 0; i--). Append i and comma-spaces to a StringBuilder, then append "Launch!".

Exercise 6: multiplyByPosition(int[] numbers)

    Goal: Multiply each element by its index value.

    Approach: Instantiate new array int[] result = new int[numbers.length];. Set result[i] = numbers[i] * i.

Exercise 7: indexOfMax(double[] values)

    Goal: Find index of highest value in array.

    Approach: Set int maxIndex = 0;. Loop starting at i = 1. If values[i] > values[maxIndex], update maxIndex = i.

Exercise 8: swapAdjacentPairs(int[] numbers)

    Goal: Swap neighboring values: [1, 2, 3, 4] becomes [2, 1, 4, 3].

    Approach: Step by 2 in loop header: for (int i = 0; i < numbers.length - 1; i += 2). Swap numbers[i] and numbers[i + 1].

Exercise 9: countMatchingIndices(String[] arr1, String[] arr2)

    Goal: Compare two equal-length arrays and count identical pairs at matching indices.

    Approach: Compare arr1[i].equals(arr2[i]) and increment match counter.

Exercise 10: repeatWord(String word, int times)

    Goal: Repeat input word times number of times into a single string.

    Approach: Run loop times iterations, appending word to a StringBuilder.

🔸 Part 2: Enhanced for-each Loops (ForEachLoopPractice.java)

All methods in this section use Java Collections (List<String>, List<Integer>, List<Double>) and should use for (Type item : collection) syntax.
Exercise 1: sumPrices(List<Double> prices)

    Goal: Sum all prices in a list.

    Approach: for (Double price : prices) { total += price; }

Exercise 2: filterLongNames(List<String> names, int minLength)

    Goal: Return a new list with names strictly longer than minLength.

    Approach: Create List<String> filtered = new ArrayList<>();. Inside loop, check name.length() > minLength before adding.

Exercise 3: countOccurrences(List<String> categories, String targetCategory)

    Goal: Count occurrences of target category.

    Approach: Check category.equals(targetCategory) on each iteration.

Exercise 4: areAllPositive(List<Integer> numbers)

    Goal: Check if all values are strictly positive (> 0).

    Approach: If num <= 0 is encountered, return false; immediately. Return true if loop completes.

Exercise 5: findLongestWord(List<String> words)

    Goal: Find and return the longest word in list.

    Approach: Track String longest = "";. If word.length() > longest.length(), update longest = word.

Exercise 6: joinWords(List<String> words)

    Goal: Join list of words into a single space-separated string.

    Approach: Append word + " " to a StringBuilder, then return .toString().trim().

Exercise 7: calculateAverageStock(List<Integer> stockLevels)

    Goal: Find average stock value as a double.

    Approach: Sum all numbers into an int total. Return (double) total / stockLevels.size().

Exercise 8: convertToUppercase(List<String> items)

    Goal: Return list with all strings converted to uppercase.

    Approach: Add item.toUpperCase() to a newly instantiated list.

Exercise 9: countStartingWith(List<String> items, char prefix)

    Goal: Count strings starting with prefix letter (case-insensitive).

    Approach: Check item.toLowerCase().startsWith(String.valueOf(prefix).toLowerCase()).

Exercise 10: sumAboveThreshold(List<Integer> values, int threshold)

    Goal: Sum only values that exceed specified threshold.

    Approach: if (val > threshold) { sum += val; }

🧪 How to Run Tests

Open terminal in activity10 directory and run:
Bash

mvn test