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

    private ListNode reverse (ListNode head){
        if (head==null || head.next ==null){
            return head;
        }
        ListNode newhead = reverse(head.next);
        head.next.next = head ;
        head.next = null;

        return newhead ;

    }
    
    public void reorderList(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode rev = reverse(slow.next);
        slow.next = null ;

        ListNode first = head;
        while (rev != null) {
            ListNode temp1 = first.next;
            ListNode temp2 = rev.next;

            first.next = rev;
            rev.next = temp1;

            first = temp1;
            rev = temp2;
        } 
             

    }
}
