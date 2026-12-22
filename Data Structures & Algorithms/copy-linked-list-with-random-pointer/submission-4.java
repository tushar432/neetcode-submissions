/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> map = new HashMap<>();

        if(head == null) return null;

        Node newHead = new Node(head.val);
        Node fst = head, newFst = newHead, sol = newHead;

        map.put(head,newHead);

        while(head.next != null) {
            newHead.next = new Node(head.next.val);
            head = head.next;
            newHead = newHead.next;
            map.put(head,newHead);
        }   

        while(fst != null) {
            newFst.random = map.get(fst.random);
            fst = fst.next;
            newFst = newFst.next;
        }

        return sol;
    }
}
