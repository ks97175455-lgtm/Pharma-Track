package co6_dp_greedy;

public class LCS {

    public void findLCS(String first,
                        String second) {

        int m = first.length();
        int n = second.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (first.charAt(i - 1)
                        == second.charAt(j - 1)) {

                    dp[i][j] =
                            dp[i - 1][j - 1] + 1;
                }

                else {

                    dp[i][j] =
                            Math.max(
                                    dp[i - 1][j],
                                    dp[i][j - 1]);
                }
            }
        }

        int index = dp[m][n];

        char[] lcs = new char[index];

        int i = m;
        int j = n;

        while (i > 0 && j > 0) {

            if (first.charAt(i - 1)
                    == second.charAt(j - 1)) {

                lcs[index - 1] =
                        first.charAt(i - 1);

                i--;
                j--;
                index--;
            }

            else if (dp[i - 1][j]
                    > dp[i][j - 1]) {

                i--;
            }

            else {

                j--;
            }
        }

        System.out.println("\nFirst String : " + first);

        System.out.println("Second String : " + second);

        System.out.print("LCS : ");

        for (char c : lcs) {

            System.out.print(c);
        }

        System.out.println();
    }
}