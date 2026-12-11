class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        // Quick check: s cannot be a subsequence if it is longer than t
        if (n > m) {
            return false;
        }
        
        // left[i] stores the earliest index in t that matches s[0...i]
        int[] left = new int[n];
        int j = 0; // pointer for t
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            left[i] = j;
            if (j < m) {
                j++;
            }
        }
        
        // If the whole string s already matches t without any changes
        if (left[n - 1] < m) {
            return true;
        }
        
        // right[i] stores the latest index in t that matches s[i...n-1]
        int[] right = new int[n];
        j = m - 1; // pointer for t from the end
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            right[i] = j;
            if (j >= 0) {
                j--;
            }
        }
        
        // Try replacing s[i] for every index i from 0 to n - 1
        for (int i = 0; i < n; i++) {
            // Earliest index in t after matching prefix s[0...i-1]
            int prevEnd = (i == 0) ? -1 : left[i - 1];
            
            // Latest index in t before matching suffix s[i+1...n-1]
            int nextStart = (i == n - 1) ? m : right[i + 1];
            
            // We need at least one character in t between prevEnd and nextStart
            // to act as our replaced character s[i]
            if (prevEnd + 1 < nextStart) {
                return true;
            }
        }
        
        return false;
    }
}