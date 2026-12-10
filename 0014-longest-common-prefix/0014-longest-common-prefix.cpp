class Solution {
public:
    string longestCommonPrefix(vector<string>& strs) {
        if (strs.empty()) {
            return "";
        }

        // Compare characters of the first string against all other strings
        for (int i = 0; i < strs[0].length(); ++i) {
            char currentChar = strs[0][i];

            for (int j = 1; j < strs.size(); ++j) {
                // Stop if we reach the end of any string or find a mismatch
                if (i == strs[j].length() || strs[j][i] != currentChar) {
                    return strs[0].substr(0, i);
                }
            }
        }

        return strs[0];
    }
};