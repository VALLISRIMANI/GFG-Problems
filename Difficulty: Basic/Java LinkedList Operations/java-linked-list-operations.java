class Solution {
    public void addFirst(LinkedList<Integer> l, int x) {
        // code here
        l.addFirst(x);
    }

    public void addLast(LinkedList<Integer> l, int x) {
        // code here
        l.addLast(x);
    }

        
    public int removeFirst(LinkedList<Integer> l) {
        // code here
        return l.isEmpty() ? -1 : l.removeFirst();
    }
        

    public int removeLast(LinkedList<Integer> l) {
        // code here
        return l.isEmpty() ? -1 : l.removeLast();
    }

    public int get(LinkedList<Integer> l, int index) {
        // code here
        return index < 0 || index >= l.size() ? -1 : l.get(index);
    }

    public int size(LinkedList<Integer> l) {
        // code here
        return l.isEmpty() ? 0 : l.size();
    }
}