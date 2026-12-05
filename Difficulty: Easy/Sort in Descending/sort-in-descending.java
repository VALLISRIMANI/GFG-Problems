class Solution {
    public void sortInDesc(int[] arr) {
        // code here
        int[] sorted = Arrays.stream(arr)
                              .boxed()
                              .sorted((a, b) -> b.compareTo(a))
                              .mapToInt(Integer::intValue)
                              .toArray();
        
        System.arraycopy(sorted, 0, arr, 0, arr.length);                              
    }
}