class Solution {
    boolean check(int t[],int k,long m){
        int w=1,c=0;
        for(int x:t){
            if(c>m) return false;
            else if(c+x>m){
                w++;c=x;
                if(w>k) return false;
            }
            else c+=x;
        }
        return true;
    }
    public int splitArray(int[] a, int k) {
        long l=-1,h=0,ans=0;
        for(int x:a){
            l=Math.max(x,l);
            h+=x;
        }
        while(l<=h){
            long m=l+(h-l)/2;
            if(check(a,k,m)){
                ans=m;
                h=m-1;
            }
            else l=m+1;
        }
        return (int)ans;
    }
}