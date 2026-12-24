class Solution {
    public void binSort(int[] arr) {
        // code here
        int left = 0;
        
        while (arr[left] == 0 && left < arr.length - 1) {
            left++;
        }
        
        for (int right = left + 1; right < arr.length; right++) {
            if (arr[right] == 0 && arr[left] == 1) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
            }
        }
    }
}