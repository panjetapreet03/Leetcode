/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode Modiji = headA;
        ListNode RahulBhai = headB;

        while (Modiji != RahulBhai) {
            Modiji = (Modiji == null) ? headB : Modiji.next;
            RahulBhai = (RahulBhai == null) ? headA : RahulBhai.next;
        }

        return Modiji;
    }
}