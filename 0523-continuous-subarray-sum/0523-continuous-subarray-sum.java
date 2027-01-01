public class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> remainderIndex = new HashMap<>();
        remainderIndex.put(0, -1);

        int prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int rem = (k == 0) ? prefixSum : prefixSum % k;

            if (remainderIndex.containsKey(rem)) {
                if (i - remainderIndex.get(rem) >= 2) {
                    return true;
                }
            } else {
                remainderIndex.put(rem, i);
            }
        }

        return false;
    }
}