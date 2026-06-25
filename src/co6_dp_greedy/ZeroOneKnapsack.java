package co6_dp_greedy;

public class ZeroOneKnapsack {

    public void solve(int capacity,
                      int[] weights,
                      int[] profits) {

        int n = weights.length;

        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= capacity; w++) {

                if (weights[i - 1] <= w) {

                    dp[i][w] =
                            Math.max(
                                    profits[i - 1]
                                            + dp[i - 1][w - weights[i - 1]],
                                    dp[i - 1][w]);
                }

                else {

                    dp[i][w] =
                            dp[i - 1][w];
                }
            }
        }

        System.out.println(
                "\nMaximum Profit : "
                        + dp[n][capacity]);
    }
}