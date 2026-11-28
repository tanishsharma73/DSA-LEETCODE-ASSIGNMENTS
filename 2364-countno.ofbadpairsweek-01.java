import java.util.HashMap;
import java.util.Map;

class Solution {
    public long countBadPairs(int[] nums) {
        long n = nums.length;
        long totalPairs = n * (n - 1) / 2;
        long goodPairs = 0;

        Map<Long, Long> freq = new HashMap<>();

        for (int i = 0; i < n; i++) {
            long diff = (long) nums[i] - i;
            goodPairs += freq.getOrDefault(diff, 0L);
            freq.put(diff, freq.getOrDefault(diff, 0L) + 1);
        }

        return totalPairs - goodPairs;
    }
}