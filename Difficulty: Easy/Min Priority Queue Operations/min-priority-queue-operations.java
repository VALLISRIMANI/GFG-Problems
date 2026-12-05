class MinPriorityQueue {
    // Initialize your priority queue
    PriorityQueue<Integer> minPQ = new PriorityQueue<>();
    
    public void push(int x) {
        // Insert x into the priority queue
        minPQ.add(x);
    }

    public int pop() {
        // Remove and return the smallest element
        return minPQ.isEmpty() ? -1 : minPQ.poll();
    }

    public int peek() {
        // Return the smallest element, or -1 if empty
        return minPQ.isEmpty() ? -1 : minPQ.peek();
    }

    public boolean isEmpty() {
        // Check whether the priority queue is empty
        return minPQ.isEmpty();
    }

    public int size() {
        // Return the size of the priority queue
        return minPQ.size();
    }
}