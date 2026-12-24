class Solution {
public:
    int lengthOfLongestSubstring(string s) {
        unordered_set<char> window;
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); ++right) {
            char currentChar = s[right];

            // Shrink the window from the left until the duplicate is removed
            while (window.count(currentChar)) {
                window.erase(s[left]);
                ++left;
            }

            window.insert(currentChar);
            maxLength = max(maxLength, right - left + 1);
        }

        return maxLength;
    }
};