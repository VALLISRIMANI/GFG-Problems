class Solution {
    public int firstDigit(int n) {
        // code here
        int result = 0;
        
        while (n > 0) {
            result = n % 10;
            n /= 10;
        }
        
        return result;
    }
}