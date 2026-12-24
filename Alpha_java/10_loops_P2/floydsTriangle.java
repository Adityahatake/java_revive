public class floydsTriangle {

    public static void floyds_Triangle(int n) {
        int num =1; 
        for (int i = 1; i <= n; i++) {
            for(int j=1; j<=i; j++){
                System.out.print(num);
                num++;

            }
            System.out.println();
        }
        

        
    }
    public static void main(String[] args) {
        floyds_Triangle(5);
        
    }
    class Solution {
    Boolean[][][] dp;
    String s1, s2;
    int n, m;

    

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;

        n = s1.length();
        m = s2.length();

        dp = new Boolean[n + 1][m + 1][2001];

        return dfs(0, 0, 1000);
    }

    private boolean dfs(int i, int j, int diff) {

        if (i == n && j == m) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        // Parse numbers from s1
        int num = 0;

        for (int x = i; x < n && Character.isDigit(s1.charAt(x)); x++) {
            num = num * 10 + (s1.charAt(x) - '0');

            if (dfs(x + 1, j, diff + num)) {
                return dp[i][j][diff] = true;
            }
        }

        // Parse numbers from s2
        num = 0;

        for (int x = j; x < m && Character.isDigit(s2.charAt(x)); x++) {
            num = num * 10 + (s2.charAt(x) - '0');

            if (dfs(i, x + 1, diff - num)) {
                return dp[i][j][diff] = true;
            }
        }

        // Both positions contain letters
        if (diff == 1000) {

            if (i < n && j < m &&
                Character.isLetter(s1.charAt(i)) &&
                Character.isLetter(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

                if (dfs(i + 1, j + 1, diff)) {
                    return dp[i][j][diff] = true;
                }
            }

        } else if (diff > 1000) {

            // s1 has unmatched wildcard characters
            if (j < m && Character.isLetter(s2.charAt(j))) {
                if (dfs(i, j + 1, diff - 1)) {
                    return dp[i][j][diff] = true;
                }
            }

        } else {

            // s2 has unmatched wildcard characters
            if (i < n && Character.isLetter(s1.charAt(i))) {
                if (dfs(i + 1, j, diff + 1)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        return dp[i][j][diff] = false;
    }
}
}