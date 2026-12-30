class Solution {
public:
    string stoneGameIII(vector<int>& stoneValue) {
        int n = stoneValue.size();
        vector<int> dp(n + 1, 0);
        for (int i = n - 1; i >= 0; i--) {
             dp[i] = stoneValue[i] - dp[i + 1];

            // Option 2: 2 stones uthana (agar available hain)
            if (i + 1 < n) {
                int twoStones = stoneValue[i] + stoneValue[i + 1];
                dp[i] = max(dp[i], twoStones - dp[i + 2]);
            }

            // Option 3: 3 stones uthana (agar available hain)
            if (i + 2 < n) {
                int threeStones = stoneValue[i] + stoneValue[i + 1] + stoneValue[i + 2];
                dp[i] = max(dp[i], threeStones - dp[i + 3]);
            }
        }

        // dp[0] Alice aur Bob ke score ka final difference hai
        if (dp[0] > 0) return "Alice";
        if (dp[0] < 0) return "Bob";
        return "Tie";
        }
};