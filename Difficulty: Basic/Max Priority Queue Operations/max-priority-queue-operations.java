class MaxPriorityQueue {
    // Initialize your priority queue
    PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
    
    public void push(int x) {
        // Insert x into the priority queue
        maxPQ.add(x);
    }

    public int pop() {
        // Remove and return the smallest element
        return maxPQ.isEmpty() ? -1 : maxPQ.poll();
    }

    public int peek() {
        // Return the smallest element, or -1 if empty
        return maxPQ.isEmpty() ? -1 : maxPQ.peek();
    }

    public boolean isEmpty() {
        // Check whether the priority queue is empty
        return maxPQ.isEmpty();
    }

    public int size() {
        // Return the size of the priority queue
        return maxPQ.size();
    }
}