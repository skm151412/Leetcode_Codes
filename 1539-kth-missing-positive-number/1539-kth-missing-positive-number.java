class Solution {
    public int findKthPositive(int[] a, int k) {
        int n=a.length;
        int l=0,h=n-1;
        while(l<=h){
            int m=l+(h-l)/2;
            if(a[m]-m-1<k){
                l=m+1;
            }else h=m-1;
        }
        return l+k;

    }
}