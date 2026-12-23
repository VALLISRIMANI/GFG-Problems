class Solution {
    public ArrayList<Integer> nextFreqGreater(int[] arr) {
        // code here
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        
        Stack<Integer> st = new Stack<>();
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && freqMap.get(st.peek()) <= freqMap.get(arr[i])) {
                st.pop();
            }
            
            result.add(0, st.isEmpty() ? -1 : st.peek());
        
            st.push(arr[i]);
        }
        
        return result;
    }
}