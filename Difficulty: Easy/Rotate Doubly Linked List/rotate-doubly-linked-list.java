/* Structure of a doubly link list node
class Node {
    int data;
    Node prev, next;
    Node(int x) {
        data = x;
        prev = null;
        next = null;
    }
}*/

class Solution {
    public Node rotateDLL(Node head, int k) {
        // code here
        if (head == null || head.next == null || k <= 0) {
            return head;
        }
        
        Node temp = head;
        for (int i = 0; i < k - 1 && temp.next != null; i++) {
            temp = temp.next;
        }
        
        if (temp.next == null) {
            return head;
        }
        
        Node kthNode = temp;
        
        while (temp.next != null) {
            temp = temp.next;
        }
        
        temp.next = head;
        head.prev = temp;
        
        Node newHead = kthNode.next;
        newHead.prev = null;
        kthNode.next = null;
        
        return newHead;
    }
}