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
    public ListNode oddEvenList(ListNode head) {
        ListNode odd=new ListNode(-1,null);
        ListNode even=new ListNode(-1,null);
        ListNode otemp=odd;
        ListNode etemp=even;
        ListNode curr=head;
        int c=1;
        while(curr!=null){
            if(c%2!=0){
                ListNode temp1=new ListNode(curr.val,null);
                otemp.next=temp1;
                otemp=temp1;
            }
            else{
                ListNode temp2=new ListNode(curr.val,null);
                etemp.next=temp2;
                etemp=temp2;
            }
            curr=curr.next;
            c=c+1;
        }
        otemp.next=even.next;
        return odd.next;
    }
}