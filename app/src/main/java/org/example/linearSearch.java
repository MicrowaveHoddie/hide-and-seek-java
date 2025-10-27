package org.example;

import java.util.ArrayList;
import java.util.Objects;

public class linearSearch {
    public static void search(ArrayList<Fuzzy> arr, String target) {
        for (int i = 0; i < arr.size(); i++) {
            if (Objects.equals(arr.get(i).color, target)) {
                System.out.println("Found a Fuzzy with the color " +  target + " at the index of: " + i);
            }
        }
        System.out.println("No Fuzzy with color " + target + " found.");
    }
}
