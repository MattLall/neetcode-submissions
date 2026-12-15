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
        ListNode dummy = head;
        int length = 0;
        while (dummy != null) {
            length++;
            dummy = dummy.next;
        }
        if(length==1){
            return null;
        }
        ListNode prev = null;
        dummy = head;
        int count = 0;
        while(dummy!=null){
            count++;
            prev=dummy;
            dummy=dummy.next;
            if(length-count==n){
                prev.next=dummy.next;
            }
        }

        return head;
    }
}
