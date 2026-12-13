class Solution {
    public int numJewelsInStones(String j, String s) {
        HashSet<Character> set=new HashSet<>();
        int ans=0;
        for(char c:j.toCharArray()) set.add(c);
        for(char c:s.toCharArray()) if(set.contains(c)) ans++;
        return ans;
    }
}