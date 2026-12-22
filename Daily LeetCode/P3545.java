// 3545. Minimum Deletions for At Most K Distinct Characters

/* You are given a string s consisting of lowercase English letters, and an integer k.
Your task is to delete some (possibly none) of the characters in the string so that the number of distinct characters in the resulting string is at most k.
Return the minimum number of deletions required to achieve this. */

class Solution {
    public int minDeletion(String s, int k) {
        int res = 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        for (char c : s.toCharArray())
            hm.put(c, hm.getOrDefault(c, 0) + 1);
        ArrayList<Integer> al = new ArrayList<>();
        for (Map.Entry<Character, Integer> en : hm.entrySet())
            al.add(en.getValue());
        Collections.sort(al);
        for (int i = 0; i < hm.size() - k; i++)
            res += al.get(i);
        return res;
    }
}