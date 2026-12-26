public class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int left = 0;
        int right = n - 1;
        int pos = n - 1;

        while (left <= right) {
            int leftAbs = Math.abs(nums[left]);
            int rightAbs = Math.abs(nums[right]);

            if (leftAbs > rightAbs) {
                result[pos] = leftAbs * leftAbs;
                left++;
            } else {
                result[pos] = rightAbs * rightAbs;
                right--;
            }
            pos--;
        }

        return result;
    }
}