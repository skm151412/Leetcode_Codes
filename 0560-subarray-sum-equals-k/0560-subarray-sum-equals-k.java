class Solution {
    public int subarraySum(int[] a, int k) {
        int c = 0;

        for(int i=0;i<a.length;i++){
            int s=0;

            for(int j=i;j<a.length;j++){
                s+=a[j];

                if(s==k) c++;
            }
        }
        return c;
    }
}