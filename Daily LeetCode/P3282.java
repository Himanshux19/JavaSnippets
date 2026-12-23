// 3282. Reach End of Array With Max Score

/* You are given an integer array nums of length n.
Your goal is to start at index 0 and reach index n - 1. You can only jump to indices greater than your current index.
The score for a jump from index i to index j is calculated as (j - i) * nums[i].
Return the maximum possible total score by the time you reach the last index. */

class Solution {
    public long findMaximumScore(List<Integer> nums) {
        int n = nums.size();
        long score = 0;
        int max = nums.get(0);
        for (int i = 1; i < n; i++) {
            score += max;
            max = Math.max(max, nums.get(i));
        }
        return score;
    }
}

class Solution {
    public long findMaximumScore(List<Integer> nums) {
        if (nums.size() == 1)
            return 0;
        long score = 0;
        int i = 0;
        for (int j = 1; j < nums.size(); j++) {
            if (nums.get(j) > nums.get(i) || j == nums.size() - 1) {
                score += (long) (j - i) * nums.get(i);
                i = j;
            }
        }
        return score;
    }
}
