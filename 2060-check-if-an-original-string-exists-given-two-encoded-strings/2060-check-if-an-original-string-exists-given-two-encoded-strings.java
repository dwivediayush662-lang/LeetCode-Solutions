class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] memo = new Boolean[41][41][2001];
        return dfs(s1, s2, 0, 0, 0, memo);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff, Boolean[][][] memo) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean ans = false;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num, memo)) {
                    ans = true;
                    break;
                }
            }
        } else if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num, memo)) {
                    ans = true;
                    break;
                }
            }
        } else if (diff == 0) {
            if (i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0, memo);
            }
        } else if (diff > 0) {
            if (j < m) {
                ans = dfs(s1, s2, i, j + 1, diff - 1, memo);
            }
        } else {
            if (i < n) {
                ans = dfs(s1, s2, i + 1, j, diff + 1, memo);
            }
        }

        return memo[i][j][diff + 1000] = ans;
    }
}