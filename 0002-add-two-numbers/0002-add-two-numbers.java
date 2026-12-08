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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
      /*  ListNode temp1=l1;
        ListNode temp2=l2;
        ListNode head=null;
        ListNode temp=null;
        int carry=0;
        int value;
        int count=1;
        while(temp1!=null && temp2!=null){
            value=temp1.val+temp2.val+carry;
            carry=value/10;
            value=value%10;
            ListNode newnode=new ListNode(value,null);
            if(count==1){
                head=newnode;
                temp=head;
            }
            else{
                temp.next=newnode;
                temp=temp.next;
            }
            count=count+1;
            temp1=temp1.next;
            temp2=temp2.next;
        }        
        while(temp1!=null && temp2==null){
            value=temp1.val+carry;
            carry=value/10;
            value=value%10;
            ListNode newnode=new ListNode(value,null);
             if(count==1){
                head=newnode;
                temp=head;
            }
            else{
                temp.next=newnode;
                temp=temp.next;
            }
            count=count+1;
            temp1=temp1.next;
        }
        while(temp1==null && temp2!=null){
            value=temp2.val+carry;
            carry=value/10;
            value=value%10;
            ListNode newnode=new ListNode(value,null);
             if(count==1){
                head=newnode;
                temp=head;
            }
            else{
                temp.next=newnode;
                temp=temp.next;
            }
            count=count+1;
            temp2=temp2.next;       
        }
        while(carry!=0){
            ListNode newnode=new ListNode(carry%10,null);
            temp.next=newnode;
            temp=temp.next;
            carry=carry/10;
        }
        return head;*/
        int carry=0;
        int sum=0;
        ListNode dummy=new ListNode(0,null);
        ListNode curr=dummy;
        ListNode temp1=l1;
        ListNode temp2=l2;
        while(temp1!=null || temp2!=null){
            if(temp1!=null){
                sum=sum+temp1.val;
                temp1=temp1.next;
            }
            if(temp2!=null){
                sum=sum+temp2.val;
                temp2=temp2.next;
            }
            sum=sum+carry;
            ListNode d=new ListNode(sum%10,null);
            curr.next=d;
            curr=d;
            carry=sum/10;
            sum=0;
        }
        while(carry!=0){
            ListNode t=new ListNode(carry%10,null);
            carry=carry/10;
            curr.next=t;
            curr=t;
        }
        return dummy.next;
    }
}
