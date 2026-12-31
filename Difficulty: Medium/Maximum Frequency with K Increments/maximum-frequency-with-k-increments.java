class Solution {
    public int maxFrequency(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int left = 0;
        long current = 0;

        for (int right = 0; right < arr.length; right++) {
            long target = arr[right];
            current += target;

            if ((right - left + 1) * target - current > k) {
                current -= arr[left];
                left++;
            }
        }

        return arr.length - left;
    }
}