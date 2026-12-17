
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {

        int n = text1.length(); // First string ki length
        int m = text2.length(); // Second string ki length

        // DP array: dono strings ke prefixes ka LCS store karega
        int[][] dp = new int[n + 1][m + 1];

        // First string ke characters par loop
        for (int i = 1; i <= n; i++) {

            // Second string ke characters par loop
            for (int j = 1; j <= m; j++) {

                // Agar dono current characters same hain
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {

                    // Match mila toh diagonal answer mein 1 add karo
                    dp[i][j] = 1 + dp[i - 1][j - 1];

                } else {

                    // Match nahi mila toh ya first character skip karo
                    // ya second character skip karo
            
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // Dono complete strings ka LCS return krna hai
        return dp[n][m];
    }
}
