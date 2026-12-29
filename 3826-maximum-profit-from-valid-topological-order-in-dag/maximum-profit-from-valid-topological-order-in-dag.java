class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prerequisites[v] |= 1 << u;
        }

        int size = 1 << n;
        int[] dp = new int[size];

        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1)
                continue;

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {
                int bit = 1 << node;

                if ((mask & bit) != 0)
                    continue;

                if ((mask & prerequisites[node]) != prerequisites[node])
                    continue;

                int newMask = mask | bit;
                int newProfit = dp[mask] + position * score[node];

                dp[newMask] = Math.max(dp[newMask], newProfit);
            }
        }

        return dp[size - 1];
    }
}