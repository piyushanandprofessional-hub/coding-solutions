
class Solution {
    public char nonRepeatingChar(String s) {

        int[] freq = new int[26];

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch - 'a']++;
        }

        // Step 2: Find first non-repeating character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (freq[ch - 'a'] == 1) {
                return ch;
            }
        }

        // Step 3: No non-repeating character
        return '$';
    }
}
