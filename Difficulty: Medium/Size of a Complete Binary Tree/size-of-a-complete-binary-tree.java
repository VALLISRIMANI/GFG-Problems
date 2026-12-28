class Solution {
    public int countNodes(Node root) {
        // code here
        if (root == null) return 0;
        return dfs(root);
    }
    
    int dfs(Node node) {
        if (node == null) return 0;
        
        return 1 + dfs(node.left) + dfs(node.right);
    }
}