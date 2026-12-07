class Solution {
     boolean check(int[] a, long c,int t){
        long p=0;
        for(int x:a){
            // p+=((x+c-1)/c);

            p+=c/x;
            if(p>=t) return true;    
        }
        return false;
        // return p<=t;
    }
    public long minimumTime(int[] a, int t) {
        long l=1;
        long h=0;
        for(int x:a){
            h=Math.max(h,(long)x*t);
        }
        long ans=-1;
        while(l<=h){
            long m=l+(h-l)/2;
            if(check(a,m,t)) {
                ans=m;
                h=m-1;
            }
            else 
                l=m+1;
        }
        return ans;
    }
}