class Solution {
    public double streamAverage(int[] arr) {
        // code here
        return Arrays.stream(arr).average().orElse(0.0);
    }

    public int streamMin(int[] arr) {
        // code here
        return Arrays.stream(arr).min().orElse(0);
    }

        
    public int streamMax(int[] arr) {
        // code here
        return Arrays.stream(arr).max().orElse(0);
    }
        

    public int streamSum(int[] arr) {
        // code here
        return Arrays.stream(arr).sum();
    }

    public int streamFilter(int[] arr) {
        // code here
        return Arrays.stream(arr).filter(n -> n % 2 != 0).max().orElse(-1);
    }
}