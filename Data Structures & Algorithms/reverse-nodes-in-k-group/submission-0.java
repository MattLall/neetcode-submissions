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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode prev =null;
        ListNode dummy = head;

        // while (dummy != null) {
            int count = 0;
            while (count<=k && dummy!=null) {
                ListNode next = dummy.next;
                dummy.next = prev;
                prev = dummy;
                // System.out.println(dummy.val);
                dummy = next;
                count++;
            }
        // }

        return prev;
    }

    // public ListNode rev(ListNode head,int k){
    //     ListNode dummy = head;

    // }
}
