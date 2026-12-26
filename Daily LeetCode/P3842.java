// 3842. Toggle Light Bulbs

/* You are given an array bulbs of integers between 1 and 100.
There are 100 light bulbs numbered from 1 to 100. All of them are switched off initially.
For each element bulbs[i] in the array bulbs:
    If the bulbs[i]th light bulb is currently off, switch it on.
    Otherwise, switch it off.
Return the list of integers denoting the light bulbs that are on in the end, sorted in ascending order. If no bulb is on, return an empty list. */

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> al = new ArrayList<>();
        boolean[] switches = new boolean[101];
        for (int x : bulbs)
            switches[x] = !switches[x];
        for (int i = 1; i <= 100; i++) {
            if (switches[i])
                al.add(i);
        }
        return al;
    }
}
