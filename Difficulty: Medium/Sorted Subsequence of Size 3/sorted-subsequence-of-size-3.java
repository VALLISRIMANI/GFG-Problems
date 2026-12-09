class Solution {
    public ArrayList<Integer> find3Numbers(int[] arr) {
        // code here
        int n = arr.length;
        
        if (n < 3) return new ArrayList<>();
        
        int smaller = arr[0];
        int bestSmaller = arr[0];
        int candidate = Integer.MAX_VALUE;
        
        for (int i = 1; i < n; i++) {
            if (arr[i] > candidate) {
                return new ArrayList<>(Arrays.asList(bestSmaller, candidate, arr[i]));
            } else if (arr[i] <= smaller) {
                smaller = arr[i];
            } else {
                bestSmaller = smaller;
                candidate = arr[i];
            }
        }
        
        return new ArrayList<>();
    }
}