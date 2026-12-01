class Solution {
    public int binaryToDecimal(String b) {
        // code here
        int result = 0;
        
        for (int i = 0; i < b.length(); i++) {
            int bit = b.charAt(i) - '0';
            result = result * 2 + bit;
        }
        
        return result;
    }
}