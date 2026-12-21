class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // diff ranges roughly from -1000 to +1000 (since max 3 consecutive digits = 999)
        memo = new Boolean[n + 1][m + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        // Case 1: s1[i] is a digit -> expand up to 3 consecutive digits and add to diff
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 2: s2[j] is a digit -> expand up to 3 consecutive digits and subtract from diff
        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < m && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return memo[i][j][diff + 1000] = true;
                }
            }
            return memo[i][j][diff + 1000] = false;
        }

        // Case 3: Both pointers are at letters (or one string has ended)
        if (diff > 0 && j < m) {
            // s1 is ahead in wildcard length, so consume one letter from s2
            return memo[i][j][diff + 1000] = dfs(s1, s2, i, j + 1, diff - 1);
        } else if (diff < 0 && i < n) {
            // s2 is ahead in wildcard length, so consume one letter from s1
            return memo[i][j][diff + 1000] = dfs(s1, s2, i + 1, j, diff + 1);
        } else if (diff == 0 && i < n && j < m && s1.charAt(i) == s2.charAt(j)) {
            // Equal length so far: letters must match directly
            return memo[i][j][diff + 1000] = dfs(s1, s2, i + 1, j + 1, 0);
        }

        return memo[i][j][diff + 1000] = false;
    }
}
