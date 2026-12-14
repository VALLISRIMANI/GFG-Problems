class Solution {
    public int[] countArray(int[] arr, int x) {
        // code here
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        int n = arr.length;
        int[] result = new int[n];
        
        for (int i = 0; i < n; i++) {
            int avg = (int) Math.floor((arr[i] + x) / 2);
            result[i] = map.containsKey(avg) ? map.get(avg) : 0;
        }
        
        return result;
    }
}
