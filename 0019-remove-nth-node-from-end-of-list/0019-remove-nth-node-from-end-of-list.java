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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode x = dummy;
        ListNode y = dummy;

        for(int i=0;i<n;i++){
            y = y.next;
        }
        while(y.next!=null){
            x = x.next;
            y = y.next;
        }
        x.next = x.next.next;
        return dummy.next;

    }
}