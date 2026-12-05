class Solution {
    public Deque<Integer> dqInsertion(List<Integer> arr) {
        // code here
        Deque<Integer> result = new LinkedList<>();
        
        for (int num : arr) {
            result.add(num);
        }
        
        return result;
    }
}