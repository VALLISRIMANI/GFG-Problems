class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        result.add(presum[0]);
        
        for (int i = 1; i < presum.length; i++) {
            result.add(presum[i] - presum[i - 1]);
        }
        
        return result;
    }
}