class Solution {
    public int findMissing(int[] arr1, int[] arr2) {
        // code here
        int xorSum = 0;
        for (int num : arr1) {
            xorSum ^= num;
        }
        
        for (int num : arr2) {
            xorSum ^= num;
        }
        
        return xorSum;
    }
}