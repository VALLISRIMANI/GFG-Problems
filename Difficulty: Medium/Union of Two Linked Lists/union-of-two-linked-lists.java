/* Linked List Node Structure
class Node {
    public int data;
    public Node next;

    public Node(int x) {
        data = x;
        next = null;
    }

}*/

class Solution {
    public Node makeUnion(Node head1, Node head2) {
        // code here
        Set<Integer> set = new HashSet<>();
        Node result = new Node(-1);
        Node tail = result;
        
        Node curr = head1;
        while (curr != null) {
            if(set.add(curr.data)) {
                tail.next = curr;
                tail = tail.next;
            }
            curr = curr.next;
        }
        
        curr = head2;
        while (curr != null) {
            if (set.add(curr.data)) {
                tail.next = curr;
                tail = tail.next;
            }
            curr = curr.next;
        }
        
        tail.next = null;
        return result.next;
    }
}