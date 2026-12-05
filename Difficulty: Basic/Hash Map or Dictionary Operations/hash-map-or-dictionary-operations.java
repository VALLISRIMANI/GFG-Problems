class MyMap {
    public void insert(Map<Integer, Integer> mp, int x, int y) {
        // code here
        mp.put(x, y);
    }

    public int get(Map<Integer, Integer> mp, int x) {
        // code here
        return mp.containsKey(x) ? mp.get(x) : -1;
    }

        
    public int size(Map<Integer, Integer> mp) {
        // code here
        return mp.size();
    }
        

    public void remove(Map<Integer, Integer> mp, int x) {
        // code here
        mp.remove(x);
    }
}