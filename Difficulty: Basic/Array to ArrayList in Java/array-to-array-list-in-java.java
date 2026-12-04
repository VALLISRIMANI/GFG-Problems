class Solution {
    public static ArrayList<Integer> fillArrayList(int arr[]) {
        // Your code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        for (int num : arr) {
            result.add(num);
        }
        
        return result;
    }
}