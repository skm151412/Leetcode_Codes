class Solution {
    public long maxProduct(int[] a) {
        int n=a.length;
        for(int i=0;i<n;i++) a[i]=Math.abs(a[i]);
        Arrays.sort(a);
        return (long)a[n-2]*a[n-1]*100000;
    }
}