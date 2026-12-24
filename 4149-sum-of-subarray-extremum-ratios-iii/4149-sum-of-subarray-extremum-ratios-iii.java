class Solution {
    public long extremumRatioSum(int[] a) {
        int n=a.length;
        long ans=0,c=1;
        for(int i=0;i<n;i++){
            if(i!=0 && a[i]==a[i-1]) c++;
            else c=1;
            ans+=c;
        }
        return ans;
    }
}