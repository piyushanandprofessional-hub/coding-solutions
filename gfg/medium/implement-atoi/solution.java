
class Solution {
    public int myAtoi(String s) {
        int n = s.length();
        int i = 0;
        int sign = 1;
        long num = 0;  // Use long instead of int

        // 1. Skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // 2. Check sign
        if (i < n && s.charAt(i) == '-') {
            sign = -1;
            i++;
        }
        else if (i < n && s.charAt(i) == '+') {
            sign = 1;
            i++;
        }

        // 3. Read digits
        while (i < n && s.charAt(i) >= '0'
                      && s.charAt(i) <= '9') {

            int digit = s.charAt(i) - '0';

            num = num * 10 + digit;

            // 4. Check overflow
            if (sign == 1 && num > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if (sign == -1 && num > 2147483648L) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int)(num * sign);
    }
}
