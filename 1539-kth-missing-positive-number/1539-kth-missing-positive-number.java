class Solution {
    public int findKthPositive(int[] a, int k) {
        HashSet<Integer> set = new HashSet<>();
        for(int x : a)
            set.add(x);
        int i = 1;
        while(k > 0) {
            if(!set.contains(i))
                k--;
            i++;
        }

        return i-1;
    }
}