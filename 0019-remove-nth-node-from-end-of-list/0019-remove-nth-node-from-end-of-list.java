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
        ListNode temp=head;
        ListNode fast=temp;
        ListNode slow=temp;
        int c=0;
        while(c!=n){
            fast=fast.next;
            c=c+1;
        }
        if(fast==null){
            head=temp.next;
            temp.next=null;
            return head;
        }
        while(fast.next!=null){
            fast=fast.next;
            slow=slow.next;
        }
        temp=slow.next;
        slow.next=slow.next.next;
        temp.next=null;
        return head;
    }
}