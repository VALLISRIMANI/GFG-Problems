class Solution {
    public int findMin(int a, int b) {
        // code here
        int minVal = Math.min(a + b, Math.min(a - b, a * b));
        
        try {
            int div = a / b;
            minVal = Math.min(minVal, div);
        } catch (ArithmeticException e) {
            
        }
        
        return minVal;
    }
}