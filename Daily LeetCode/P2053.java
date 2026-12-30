// 2053. Kth Distinct String in an Array

/* A distinct string is a string that is present only once in an array.
Given an array of strings arr, and an integer k, return the kth distinct string present in arr. If there are fewer than k distinct strings, return an empty string "".
Note that the strings are considered in the order in which they appear in the array. */

class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String, Integer> hm = new LinkedHashMap<>();
        for (String s : arr)
            hm.put(s, hm.getOrDefault(s, 0) + 1);
        for (Map.Entry<String, Integer> en : hm.entrySet()) {
            if (en.getValue() == 1) {
                if (k == 1)
                    return en.getKey();
                else
                    k--;
            }
        }
        return "";
    }
}
