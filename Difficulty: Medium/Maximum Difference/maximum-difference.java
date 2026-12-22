class Solution {
    public int findMaxDiff(int[] arr) {
        // code here
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] left = new int[n];
        
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            } 
            
            left[i] = st.isEmpty() ? 0 : st.peek();
            st.push(arr[i]);
        }
        
        st.clear();
        int[] right = new int[n];
        
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() >= arr[i]) {
                st.pop();
            } 
            
            right[i] = st.isEmpty() ? 0 : st.peek();
            st.push(arr[i]);
        }
        
        int maxDiff = 0;
        for (int i = 0; i < n; i++) {
            maxDiff = Math.max(maxDiff, Math.abs(left[i] - right[i]));
        }
        
        return maxDiff;
    }
}