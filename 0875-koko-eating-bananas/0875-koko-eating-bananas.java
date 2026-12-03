class Solution {
    boolean check(int p[],int k,int h){
        int sh=0;
        for(int x:p){
            sh+=((x+k-1)/k);
            if(sh>h)  return false;

        }
        return true;
    }
    public int minEatingSpeed(int[] p, int h) {
        int l=1;
        int ans=0;
        int mx=(int)1e-9;
        for(int x:p) mx=Math.max(x,mx);
        // int h=mx;
        while(l<=mx){
            int m=l+(mx-l)/2;
            if(check(p,m,h)){
                ans=m;
                mx=m-1;
            }
            else 
                l=m+1;
        }
        return ans;
    }
}