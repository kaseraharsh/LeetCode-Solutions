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
    public ListNode middleNode(ListNode head) {
        int length =0;
        ListNode temp= head;
        temp= head;
         int len=1;
        while(temp!= null){
            temp=temp.next;
            len++;
        }
        temp=head;
        int mid=0;
        if(len%2==0) mid=len/2;
        else mid=(len/2)+1;
        for(int i=1;i< mid; i++) temp=temp.next;
        head= temp; 
        return head;
    }
}