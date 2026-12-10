class Solution {
    public int diagonalSum(int[][] a) {
        int n=a.length;
        int j=0,s=0;
        for(int i=0;i<n;i++){
            s+=a[i][j++];
        }
        j=n-1;
        for(int i=0;i<n;i++){
            s+=a[i][j--];
        }
        if(n%2!=0){
            s-=a[n/2][n/2];
        }
        return s;
    }
}