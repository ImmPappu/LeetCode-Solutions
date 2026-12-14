class Solution {
    static int[] dp;
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
            dp = new int[n];
            Arrays.fill(dp,-1);
            return Math.min(stair(0,cost),stair(1,cost));
    }
    public int stair (int i , int[] cost){
            if(i>=cost.length) return 0;
            if(dp[i]!=-1) return dp[i];
            int jump = cost[i] + stair(i+2 , cost);
            int skip = cost[i] + stair(i+1,  cost);

            return dp[i] = Math.min(skip,jump);
        }
}