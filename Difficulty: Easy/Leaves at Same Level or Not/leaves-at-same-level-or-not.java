/* Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    private int leafLevel = -1;
    
    public boolean check(Node root) {
        // code here
        return checkLevel(root, 0);
    }

    private boolean checkLevel(Node node, int level) {
        if (node == null) {
            return true;
        }
        if (node.left == null && node.right == null) {
            if (leafLevel == -1) {
                leafLevel = level;
                return true;
            }
            return level == leafLevel;
        }
        return checkLevel(node.left, level + 1) && checkLevel(node.right, level + 1);
    }
}