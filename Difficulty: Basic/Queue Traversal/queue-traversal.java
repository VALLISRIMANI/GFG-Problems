class Solution {
    public ArrayList<Integer> queueTraversal(Queue<Integer> q) {
        // code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        while (!q.isEmpty()) {
            result.add(q.poll());
        }
        return result;
    }
}