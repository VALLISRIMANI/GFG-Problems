class Solution {
    public int nthDay(int d, int n) {
        // code here
        int rem = n % 7;
        int ans = d - rem;
        if (ans < 0) ans += 7;
        return ans;
    }
}