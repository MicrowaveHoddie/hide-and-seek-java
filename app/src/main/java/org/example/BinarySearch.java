package org.example;

import java.util.ArrayList;

public class BinarySearch {
    public static void search(ArrayList<Fuzzy> arr, String target) {
        int left = 0;
        int right = arr.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            int comparison = arr.get(mid).color.compareTo(target);

            if (comparison == 0) {
                System.out.println("Found a Fuzzy with the color " + target + " at index: " + mid);
                return;

            } else if (comparison < 0) {
                left = mid + 1;

            } else {
                right = mid - 1;

            }
        }

        System.out.println("No Fuzzy with color " + target + " found.");
    }
}
