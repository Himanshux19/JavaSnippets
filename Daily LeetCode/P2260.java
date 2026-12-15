// 2260. Minimum Consecutive Cards to Pick Up

/* You are given an integer array cards where cards[i] represents the value of the ith card. A pair of cards are matching if the cards have the same value.
Return the minimum number of consecutive cards you have to pick up to have a pair of matching cards among the picked cards. If it is impossible to have matching cards, return -1. */

class Solution {
    public int minimumCardPickup(int[] cards) {
        int minCard = Integer.MAX_VALUE;
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < cards.length; i++) {
            int x = cards[i];
            if (hm.containsKey(x)) {
                minCard = Math.min(minCard, i - hm.get(x) + 1);
                hm.put(x, i);
            } else
                hm.put(x, i);
        }
        return minCard == Integer.MAX_VALUE ? -1 : minCard;
    }
}
