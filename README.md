# Sorting and Searching Algorithm Analysis System

## Project Overview
This project is a Java-based system designed to measure and compare the performance of different sorting and searching algorithms. It analyzes how execution time scales with different array sizes and data structures.

## Algorithm Descriptions
**Selection Sort (Basic Sorting):** This algorithm sorts an array by repeatedly finding the minimum element from the unsorted part and putting it at the beginning. Time Complexity: O(n*n).
**Quick Sort (Advanced Sorting):** A divide-and-conquer algorithm that picks an element as a pivot and partitions the given array around it. Time Complexity: O(n log n).
**Binary Search (Searching):** A search algorithm that finds the position of a target value within a sorted array by repeatedly dividing the search interval in half. Time Complexity: O(log n).

## Experimental Results
The following table shows the execution time measured in nanoseconds (ns) based on the program output:

| Array Size | Selection Sort (Basic) | Quick Sort (Adv) | Binary Search |
| :--- | :--- | :--- | :--- |
| 10 | 4300 ns | 5400 ns | 1500 ns |
| 100 | 98700 ns | 25400 ns | 1500 ns |
| 1000 | 7782200 ns | 234800 ns | 1300 ns |

## Performance Analysis
1. **Efficiency:** Quick Sort proved to be significantly faster than Selection Sort as the array size increased This confirms that advanced algorithms (O(n log n)) are much more efficient for large datasets than basic ones (O(n*n))
2. **Input Size Impact:** For Selection Sort, increasing the size from 100 to 1000 made the time grow dramatically, while Quick Sort grew much more slowly
3. **Search Logic:** Binary Search is extremely efficient and shows nearly constant time in this scale because it only needs a few steps to find the target. It strictly requires a sorted array to function correctly.

## Reflection
I learned that Big-O complexity actually matters in real life. When the array was small, there was almost no difference, but with 1000 elements, Selection Sort became much slower than Quick Sort. This shows that for Big Data, choosing the right algorithm is the most important part.

The hardest part was getting the Quick Sort partition logic right and making sure the Binary Search ran only after the array was sorted. It was cool to see how nanoseconds change in real-time when you just change the algorithm type.