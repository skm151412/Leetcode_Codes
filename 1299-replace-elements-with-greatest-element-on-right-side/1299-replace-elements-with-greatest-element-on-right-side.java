class Solution {
    public int[] replaceElements(int[] a) {
        int n=a.length;
        // if(n==1) reutrn new int[]{-1};
        int mx=a[n-1];
        a[n-1]=-1;
        for(int i=n-2;i>=0;i--){
            int t=a[i];
            a[i]=mx;
            mx=Math.max(mx,t);
        }
        return a;
    }
}