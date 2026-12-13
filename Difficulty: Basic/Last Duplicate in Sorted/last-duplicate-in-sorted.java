class Solution {
    public int[] dupLastIndex(int[] arr) {
        // Complete the function
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = arr.length - 1; i >= 0; i--) {
            if (map.containsKey(arr[i])) {
                return new int[]{map.get(arr[i]), arr[i]};
            }
            
            map.put(arr[i], i);
        }
        
        return new int[]{-1, -1};
    }
}
