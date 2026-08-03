// Day 160 : Calculator II

class Solution {
    public int calculate(String s) {
        int result = 0;
        int lastNum = 0;
        int num = 0;
        char op = '+';
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) 
                num = num * 10 + (ch - '0');
            if ((!Character.isDigit(ch) && ch != ' ') || i == s.length() - 1) {
                switch (op) {
                    case '+':
                        result += lastNum;
                        lastNum = num;
                        break;
                    case '-':
                        result += lastNum;
                        lastNum = -num;
                        break;
                    case '*':
                        lastNum *= num;
                        break;
                    case '/':
                        lastNum /= num;
                        break;
                }
                op = ch;
                num = 0;
            }
        }
        return result + lastNum;
    }
}
