class Solution {
    public static PriorityQueue<Integer> insertion(ArrayList<Integer> arr) {
        // code here
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();
        
        for (int num : arr) {
            minPQ.add(num);
        }
        
        return minPQ;
    }
}