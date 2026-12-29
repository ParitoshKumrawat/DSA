class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] preq = new int[n];

        for(int i = 0; i < edges.length; i++){
            int u = edges[i][0];
            int v = edges[i][1];

            preq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int[] dp = new int[totalMasks];

        Arrays.fill(dp, Integer.MIN_VALUE);
        dp[0] = 0;

        for(int mask = 0; mask < totalMasks; mask++){
            if(dp[mask] == Integer.MIN_VALUE){
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for(int i = 0; i < n; i++){
                if((mask & (1 << i)) != 0){
                    continue;
                }
                if((mask & preq[i]) != preq[i]){
                    continue;
                }
    
                int newMask = mask | (1 << i);

                dp[newMask] = Math.max(
                    dp[newMask], 
                    dp[mask] + score[i] * position
                );
            }
        }

        return dp[totalMasks - 1];
    }
}