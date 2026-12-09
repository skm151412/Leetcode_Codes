class Solution {
    public int subarraySum(int[] a, int k) {
        int c = 0;

        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int s=0;
        for(int x:a){
            s+=x;
            c+=map.getOrDefault(s-k,0);
            map.put(s,map.getOrDefault(s,0)+1);
        }
        return c;
    }
}