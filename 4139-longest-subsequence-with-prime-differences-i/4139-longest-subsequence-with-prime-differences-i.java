class Solution {
    public int longestGoodSubsequence(int[] a) {
        int n=a.length;
        return n%2==0?n/2:n/2+1;
    }
}