class Solution {
    public int maxLevel(int x, int f, int s, int t) {
        while(t > 0 && x < 100) {
            if(x < 70 && t >= f) {
                t -= f;
                x++;
            }
            else if(x >= 70 && t >= s) {
                t -= s;
                x++;
            }
            else break;
        }
        return x;
    }
}