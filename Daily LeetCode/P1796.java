// 1796. Second Largest Digit in a String

/* Given an alphanumeric string s, return the second largest numerical digit that appears in s, or -1 if it does not exist.
An alphanumeric string is a string consisting of lowercase English letters and digits. */

class Solution {
    public int secondHighest(String s) {
        int largest = -1, secondLargest = -1;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                int x = Character.getNumericValue(c);
                if (x > largest) {
                    secondLargest = largest;
                    largest = x;
                } else if (x < largest && x > secondLargest)
                    secondLargest = x;
            }
        }
        return secondLargest;
    }
}
