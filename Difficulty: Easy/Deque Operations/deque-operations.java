class MyDeque {
    Deque<Integer> d;
    public MyDeque() {
        // Initialize your data structure here
        d = new LinkedList<>();
    }

    public void addFront(int x) {
        // code here
        d.addFirst(x);
    }

    public void addBack(int x) {
        // code here
        d.addLast(x);
    }

        
    public int removeFront() {
        // code here
        return d.isEmpty() ? -1 : d.removeFirst();
    }
        

    public int removeBack() {
        // code here
        return d.isEmpty() ? -1 : d.removeLast();
    }

    public int elementAtFront() {
        // code here
        return d.isEmpty() ? -1 : d.getFirst();
    }

        
    public int elementAtBack() {
        // code here
        return d.isEmpty() ? -1 : d.getLast();
    }
        

    public boolean isEmpty() {
        // code here
        return d.isEmpty();
    }

    public int size() {
        // code here
        return d.size();
    }
}