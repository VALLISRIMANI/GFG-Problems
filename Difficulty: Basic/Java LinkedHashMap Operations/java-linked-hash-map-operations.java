class Solution {
    public void put(LinkedHashMap<Integer, Integer> map, int key, int value) {
        // code here
        map.put(key, value);
    }

    public int get(LinkedHashMap<Integer, Integer> map, int key) {
        // code here
        return map.containsKey(key) ? map.get(key) : -1;
    }

        
    public int remove(LinkedHashMap<Integer, Integer> map, int key) {
        // code here
        return map.containsKey(key) ? map.remove(key) : -1;
    }
        

    public boolean containsKey(LinkedHashMap<Integer, Integer> map, int key) {
        // code here
        return map.containsKey(key);
    }

    public int size(LinkedHashMap<Integer, Integer> map) {
        // code here
        return map.size();
    }

    public boolean isEmpty(LinkedHashMap<Integer, Integer> map) {
        // code here
        return map.isEmpty();
    }
}