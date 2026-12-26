class Solution {
    public int minCostClimbingStairs(int[] c) {
        int n=c.length+1,ans=0;
        int p1=0,p2=0;
        // int[] dp=new int[n];
        for(int i=2;i<n;i++){
            ans=Math.min(c[i-1]+p2,c[i-2]+p1);
            p1=p2;
            p2=ans;
        }
        return ans;
        
    }
}