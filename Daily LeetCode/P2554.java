// 2554. Maximum Number of Integers to Choose From a Range I

/* You are given an integer array banned and two integers n and maxSum. You are choosing some number of integers following the below rules:
The chosen integers have to be in the range [1, n].
Each integer can be chosen at most once.
The chosen integers should not be in the array banned.
The sum of the chosen integers should not exceed maxSum.
Return the maximum number of integers you can choose following the mentioned rules. */

class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        HashSet<Integer> hs = new HashSet<>();
        for (int x : banned)
            hs.add(x);
        int count = 0;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            if (!hs.contains(i)) {
                if (sum + i > maxSum)
                    break;
                sum += i;
                count++;
            }
        }
        return count;
    }
}
