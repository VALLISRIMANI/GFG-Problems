import java.util.*;

class Solution {
    public ArrayList<Integer> findEvenOccurrences(int[] arr) {
        // code here
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        ArrayList<Integer> result = new ArrayList<Integer>();
        for (int num : arr) {
            if (map.get(num) % 2 == 0 && !result.contains(num)) {
                result.add(num);
            }
        }
        
        return result.isEmpty() ? new ArrayList<>(Arrays.asList(-1)) : result;
    }
}