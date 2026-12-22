/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {

        if(head == null) return null;

        ListNode toUpdate = head;
        ListNode iterator = head.next;

        head.next = null;

        while(iterator != null) {
            ListNode hold = iterator.next;
            iterator.next = toUpdate;
            toUpdate = iterator;
            iterator = hold;
        }
        return toUpdate;
    }
}
