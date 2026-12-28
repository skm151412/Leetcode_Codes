class Solution {
    public int paintWalls(int[] ct, int[] tt) {
        int n=ct.length+1;
        int m=ct.length+1;
        int dp[][]=new int[n][m];
        // Arrays.fill()
        for(int j = 1; j < m; j++)
            dp[0][j] = (int)1e9;
        for(int i=1;i<n;i++){
            for(int j = 1; j < m; j++){
                int c=ct[i-1];
                int t=tt[i-1]+1;
                int exc=dp[i-1][j];
                // int inc=0;
                int inc=dp[i-1][Math.max(0,j-t)]+c;
                // if(t<=j){
                // }
                dp[i][j]=Math.min(inc,exc);
            }
        }
            return dp[n-1][m-1];
    }
}