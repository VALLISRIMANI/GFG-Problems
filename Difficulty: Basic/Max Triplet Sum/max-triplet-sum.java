class Solution {
    public int maxTripletSum(List<Integer> arr) {
        // Code Here
        Collections.sort(arr, (a, b) -> b - a);
        
        return arr.get(0) + arr.get(1) + arr.get(2);
    }
}