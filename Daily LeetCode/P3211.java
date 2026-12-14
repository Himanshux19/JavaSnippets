// 3211. Generate Binary Strings Without Adjacent Zeros

/* You are given a positive integer n.
A binary string x is valid if all substrings of x of length 2 contain at least one "1".
Return all valid strings with length n, in any order. */

class Solution {
    public List<String> validStrings(int n) {
        ArrayList<String> al = new ArrayList<>();
        generate(al, "", n);
        return al;
    }

    public void generate(ArrayList<String> al, String s, int n) {
        if (s.length() == n) {
            al.add(s);
            return;
        }
        if (s.length() == 0 || s.charAt(s.length() - 1) != '0')
            generate(al, s + "0", n);
        generate(al, s + "1", n);
    }
}
