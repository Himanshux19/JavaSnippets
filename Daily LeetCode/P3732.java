// 3732. Maximum Product of Three Elements After One Replacement

/* You are given an integer array nums.
You must replace exactly one element in the array with any integer value in the range [-105, 105] (inclusive).
After performing this single replacement, determine the maximum possible product of any three elements at distinct indices from the modified array.
Return an integer denoting the maximum product achievable. */

class Solution {
    public long maxProduct(int[] nums) {
        long largest = -100000;
        long secondLargest = -100000;
        for (int num : nums) {
            int x = Math.abs(num);
            if (x > largest) {
                secondLargest = largest;
                largest = x;
            } else if (x > secondLargest)
                secondLargest = x;
        }
        return largest * secondLargest * 100000;
    }
}
