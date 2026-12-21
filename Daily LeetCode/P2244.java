// 2244. Minimum Rounds to Complete All Tasks

/* You are given a 0-indexed integer array tasks, where tasks[i] represents the difficulty level of a task. In each round, you can complete either 2 or 3 tasks of the same difficulty level.
Return the minimum rounds required to complete all the tasks, or -1 if it is not possible to complete all the tasks. */

class Solution {
    public int minimumRounds(int[] tasks) {
        int rounds = 0;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int x : tasks)
            hm.put(x, hm.getOrDefault(x, 0) + 1);
        for (Map.Entry<Integer, Integer> en : hm.entrySet()) {
            int value = en.getValue();
            if (value == 1)
                return -1;
            if (value % 3 == 0)
                rounds += value / 3;
            else
                rounds += value / 3 + 1;
        }
        return rounds;
    }
}
