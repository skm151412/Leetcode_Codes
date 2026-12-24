class Solution {
    static int n=45;
    static int[] a;
    static{
        a=new int[n+1];
        a[1]=1;a[2]=2;
        for(int i=3;i<=n;i++) a[i]=a[i-1]+a[i-2];
    }
    public int climbStairs(int s) {
        return a[s];
    }
}