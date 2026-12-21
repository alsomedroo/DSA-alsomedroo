class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int n = events.length;
        long[][] dp = new long[n][3];
        for(int i = 0 ; i<n ; i++){
            for(int s = 0 ; s<3 ; s++){
                long sum = 0;
                long pen = 0;
                long best = Long.MIN_VALUE;
                int a = (s+1)%3;
                int b = (s+2)%3;
                for(int l = i ; l>=0 ; l--){
                    sum+=events[l][s];
                    pen+=(long)decay[s]*(i-l);
                    long base = l == 0?0 : Math.max(dp[l-1][a]-transitionCost[a][s],dp[l-1][b]-transitionCost[b][s]);
                    best = Math.max(best,base+sum-pen);
                }
                dp[i][s] = best;
            }
            
        }
        return Math.max(dp[n-1][0],Math.max(dp[n-1][1],dp[n-1][2]));
    }
}