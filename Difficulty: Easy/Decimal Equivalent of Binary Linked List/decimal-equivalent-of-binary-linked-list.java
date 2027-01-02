/* Structure of LinkedList Node
class Node {
    int data;   // data is either 0 or 1
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
};
*/
class Solution {
    private static final long MOD = 1_000_000_007L;
    
    public int decimalValue(Node head) {
        // code here
        long ans = 0;
        Node curr = head;

        while (curr != null) {
            ans = (ans * 2 + curr.data) % MOD;
            curr = curr.next;
        }

        return (int) ans;
    }
};