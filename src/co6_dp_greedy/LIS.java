package co6_dp_greedy;

public class LIS {

    public void findLIS(int[] arr) {

        int n = arr.length;

        int[] dp = new int[n];

        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {

            dp[i] = 1;
            parent[i] = -1;
        }

        int maxLength = 1;
        int lastIndex = 0;

        for (int i = 1; i < n; i++) {

            for (int j = 0; j < i; j++) {

                if (arr[i] > arr[j]
                        && dp[i] < dp[j] + 1) {

                    dp[i] = dp[j] + 1;

                    parent[i] = j;
                }
            }

            if (dp[i] > maxLength) {

                maxLength = dp[i];

                lastIndex = i;
            }
        }

        System.out.println("\nInput Array");

        for (int value : arr) {

            System.out.print(value + " ");
        }

        System.out.println();

        System.out.println("\nLength of LIS : " + maxLength);

        int[] sequence = new int[maxLength];

        int index = maxLength - 1;

        while (lastIndex != -1) {

            sequence[index--] = arr[lastIndex];

            lastIndex = parent[lastIndex];
        }

        System.out.print("Longest Increasing Subsequence : ");

        for (int value : sequence) {

            System.out.print(value + " ");
        }

        System.out.println();
    }
}