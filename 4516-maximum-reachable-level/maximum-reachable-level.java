class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 70 && t >= fastRate) {
            x++;
            t -= fastRate;
        }
        while (x < 100 && t >= slowRate) {
            x++;
            t -= slowRate;
        }
        return x;
    }
}