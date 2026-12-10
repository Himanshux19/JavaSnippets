// 2295. Replace Elements in an Array

/* You are given a 0-indexed array nums that consists of n distinct positive integers. Apply m operations to this array, where in the ith operation you replace the number operations[i][0] with operations[i][1].
It is guaranteed that in the ith operation:
operations[i][0] exists in nums.
operations[i][1] does not exist in nums.
Return the array obtained after applying all the operations. */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < n; i++)
            hm.put(nums[i], i);
        for (int[] a : operations) {
            int idx = hm.get(a[0]);
            hm.remove(a[0]);
            hm.put(a[1], idx);
            nums[idx] = a[1];
        }
        return nums;
    }
}
