// 1685. Sum of Absolute Differences in a Sorted Array

/* You are given an integer array nums sorted in non-decreasing order.
Build and return an integer array result with the same length as nums such that result[i] is equal to the summation of absolute differences between nums[i] and all the other elements in the array.
In other words, result[i] is equal to sum(|nums[i]-nums[j]|) where 0 <= j < nums.length and j != i (0-indexed). */

class Solution {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        int[] prefSum = new int[n];
        int[] suffSum = new int[n];
        prefSum[0] = nums[0];
        suffSum[n - 1] = nums[n - 1];
        for (int i = 1; i < n; i++) {
            prefSum[i] = prefSum[i - 1] + nums[i];
            suffSum[n - i - 1] = suffSum[n - i] + nums[n - i - 1];
        }
        for (int i = 0; i < n; i++)
            res[i] = (nums[i] * i) - prefSum[i] + (suffSum[i] - (nums[i] * (n - i - 1)));
        return res;
    }
}
