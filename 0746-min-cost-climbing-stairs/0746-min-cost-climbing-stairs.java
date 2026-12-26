class Solution {
    static int dp[],n;
    static{
        n=1001;
    }

    public int minCostClimbingStairs(int[] c) {
        int n=c.length+1;
        int[] dp=new int[n];
        for(int i=2;i<n;i++){
            dp[i]=Math.min(c[i-1]+dp[i-1],c[i-2]+dp[i-2]);
        }
        return dp[n-1];
        
    }
}