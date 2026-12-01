class Solution {
    public ArrayList<Integer> printNumbers(int n) {
        // code here
        ArrayList<Integer> result = new ArrayList<Integer>();
        
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) continue;
            else if (i % 7 == 0) break;
            else result.add(i);
        }
        
        return result;
    }
}