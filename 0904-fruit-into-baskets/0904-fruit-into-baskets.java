import java.util.*;

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> map = new HashMap<>();  // type -> window mein kitni baar
        int left = 0, best = 0;

        for (int right = 0; right < fruits.length; right++) {
            // 1) add
            map.put(fruits[right], map.getOrDefault(fruits[right], 0) + 1);

            // 2) invalid: 2 se zyada types
            while (map.size() > 2) {
                int leftFruit = fruits[left];
                map.put(leftFruit, map.get(leftFruit) - 1);
                if (map.get(leftFruit) == 0) {
                    map.remove(leftFruit);   // poora nikal gaya, size ghatega
                }
                left++;
            }

            // 3) update
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna