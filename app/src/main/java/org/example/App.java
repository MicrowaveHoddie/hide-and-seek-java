package org.example;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        FuzzyListGenerator fuzzyListGenerator = new FuzzyListGenerator();
        System.out.println("Hello and welcome to the Fuzzy color finder!");
        System.out.print("Please enter the color you're searching for: ");
        String color = sc.nextLine().trim();

        System.out.println("\n--- LINEAR SEARCH ---");
        System.out.println("Sorted List:");
        linearSearch.search(fuzzyListGenerator.sortedRainbowFuzzies(), color);

        System.out.println("\nUnsorted List:");
        linearSearch.search(fuzzyListGenerator.randomizedRainbowFuzzies(), color);

        System.out.println("\n--- BINARY SEARCH ---");
        System.out.println("Sorted List:");
        BinarySearch.search(fuzzyListGenerator.sortedRainbowFuzzies(), color);

        System.out.println("\nUnsorted List:");
        BinarySearch.search(fuzzyListGenerator.randomizedRainbowFuzzies(), color);

        System.out.println("Search completed. Have a colorful day!");

        sc.close();
    }
}
