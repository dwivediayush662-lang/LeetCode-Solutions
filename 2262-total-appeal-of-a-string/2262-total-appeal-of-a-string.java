import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            
            // Number of valid starting points after the previous occurrence of s[i]
            long leftChoices = i - lastSeen[ch];
            // Number of valid ending points from index i to the end of the string
            long rightChoices = n - i;
            
            totalAppeal += leftChoices * rightChoices;
            lastSeen[ch] = i;
        }

        return totalAppeal;
    }
}