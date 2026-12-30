/* Structure of Tree Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/

class Solution {
    public int countAllPaths(Node root, int k) {
        // code here
        Map<Long, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0L, 1);
        return dfs(root, 0L, k, prefixCount);
    }
    
    private int dfs(Node node, long currSum, long k, Map<Long, Integer> prefixCount) {
        if (node == null) return 0;
        
        currSum += node.data;
        int paths = prefixCount.getOrDefault(currSum - k, 0);
        
        prefixCount.put(currSum, prefixCount.getOrDefault(currSum, 0) + 1);
        paths += dfs(node.left, currSum, k, prefixCount);
        paths += dfs(node.right, currSum, k, prefixCount);
        
        prefixCount.put(currSum, prefixCount.get(currSum) - 1);
        return paths;
    }
}