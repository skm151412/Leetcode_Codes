class Solution {
    public String defangIPaddr(String s) {
        String ans="";
        for(char c:s.toCharArray()){
            if(c=='.') ans+="[.]";
            else ans+=c;
        }
        return ans;
    }
}