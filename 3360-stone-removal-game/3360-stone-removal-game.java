class Solution {
    public boolean canAliceWin(int n) {
        int ans=0,c=10;
        while(n>0){
            if(n>=c) {
                n-=c;
                ans++;
                c--;
            }
            else{
                break;
            }
        }
        return ans%2==1;
    }
}