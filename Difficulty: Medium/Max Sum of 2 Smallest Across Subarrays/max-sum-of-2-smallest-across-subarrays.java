class Solution {
    public int maxSum(int arr[]) {
        // code here
        int maxSum = arr[0] + arr[1];
        
        for (int i = 1; i < arr.length - 1; i++) {
            maxSum = Math.max(maxSum, arr[i] + arr[i + 1]);
        }
        
        return maxSum;
    }
}