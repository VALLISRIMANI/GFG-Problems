class Solution {
    public Queue<Integer> qInsertion(int[] arr) {
        // code here
        Queue<Integer> q = new LinkedList<>();
        
        for (int num : arr) {
            q.offer(num);
        }
        
        return q;
    }
}