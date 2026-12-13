# Implement Atoi

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, convert it into a 32-bit signed integer (similar to the atoi() function) without using any built-in conversion functions.
The conversion follows these rules:

- Ignore Leading Whitespaces: Skip all leading whitespace characters.
- Check Sign: If the next character is either '+' or '-', take it as the sign of the number. If no sign is present, assume the number is positive.
- Read Digits: Read the digits and ignore any leading zeros. Stop reading when a non-digit character is encountered or the end of the string is reached. If no digits are found, return 0.
- Handle Overflow: If the number exceeds the range of a 32-bit signed integer:Return 2³¹ − 1 (i.e., 2147483647) if it is greater than the maximum value.Return −2³¹ (i.e., -2147483648) if it is smaller than the minimum value.

Return the final integer value.

 **Examples:** 

```
Input: s = "-123"
Output: -123
Explanation: It is possible to convert -123 into an integer so we returned in the form of an integer

```

```
Input: s = " -"
Output: 0
Explanation: No digits are present, therefore the returned answer is 0.

```

```
Input: s = " 1231231231311133"
Output: 2147483647
Explanation: The converted number will be greater than 231 – 1, therefore print 231 – 1 = 2147483647.

```

```
Input: s = "-999999999999"
Output: -2147483648
Explanation: The converted number is smaller than -231, therefore print -231 = -2147483648.
```

```
Input: s = "  -0012gfg4"
Output: -12
Explanation: Nothing is read after -12 as a non-digit character ‘g’ was encountered.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T17:21:19.880Z  

```java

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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/implement-atoi/1)