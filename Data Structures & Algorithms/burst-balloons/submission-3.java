
class Solution {

    public int maxCoins(int[] nums) {

        int n = nums.length; // Original array ki length

        // Dono sides par 1 add karne ke liye n+2 size ka array
        int[] arr = new int[n + 2];

        arr[0] = 1;     // Left boundary balloon ki value 1
        arr[n + 1] = 1; // Right boundary balloon ki value 1

        // Original balloons ko new array mein copy karna
        for (int i = 0; i < n; i++) {
            arr[i + 1] = nums[i];
        }

        // DP array: interval i se j tak maximum coins store karega
        int[][] dp = new int[n + 2][n + 2];

        // Index 1 se n tak ke balloons burst karne ka maximum answer
        return solve(arr, 1, n, dp);
    }

    // i se j tak ke interval ka maximum coins calculate karega
    private int solve(int[] arr, int i, int j, int[][] dp) {

        // Agar interval empty hai toh koi balloon nahi, coins 0
        if (i > j) {
            return 0;
        }

        // Agar is interval ka answer pehle calculate ho chuka hai
        // Toh dobara calculate nahi karenge, stored answer return karenge
        if (dp[i][j] != 0) {
            return dp[i][j];
        }

        // Maximum coins store karne ke liye variable
        int maxCoins = 0;

        // Har balloon ko last burst karne ki possibility check karenge
        for (int k = i; k <= j; k++) {

            // Agar k last burst hoga toh uske neighbours i-1 aur j+1 honge
            // Coins = Left * Current * Right
            int coins = arr[i - 1] * arr[k] * arr[j + 1];

            // k ke left interval ke maximum coins add karo
            coins += solve(arr, i, k - 1, dp);

            // k ke right interval ke maximum coins add karo
            coins += solve(arr, k + 1, j, dp);

            // Sabhi possibilities mein maximum coins select karo
            maxCoins = Math.max(maxCoins, coins);
        }

        // Interval ka maximum answer DP mein save karo aur return karo
        return dp[i][j] = maxCoins;
    }
}
