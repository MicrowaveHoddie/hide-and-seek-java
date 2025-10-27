package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
  @Test
  void theTestsWork() {
    assertEquals(true, true);
  }

  @Test
    void linearTestRand() {
      FuzzyListGenerator fuzzyListGenerator = new FuzzyListGenerator();
      linearSearch.search(fuzzyListGenerator.randomizedRainbowFuzzies(), "gold");
    }
    @Test
    void linearTestSort() {
        FuzzyListGenerator fuzzyListGenerator = new FuzzyListGenerator();
        linearSearch.search(fuzzyListGenerator.sortedRainbowFuzzies(), "gold");
    }
    @Test
    void binaryTestRand() {
        FuzzyListGenerator fuzzyListGenerator = new FuzzyListGenerator();
        BinarySearch.search(fuzzyListGenerator.randomizedRainbowFuzzies(), "gold");
    }
    @Test
    void binaryTestSort() {
        FuzzyListGenerator fuzzyListGenerator = new FuzzyListGenerator();
        BinarySearch.search(fuzzyListGenerator.sortedRainbowFuzzies(), "gold");
    }
}
