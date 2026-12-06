class Solution {
    public int missingNumber(int[] nums) {
        int elementSum = 0;

        for (int i = 0; i < nums.length; i++) {
            elementSum += nums[i];
        }

        int n = nums.length;
        int indexSum = n * (n + 1) / 2;

        return indexSum - elementSum;
    }
}