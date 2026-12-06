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
        ListNode temp= head;
        int len=0;
        while(temp!= null){
            temp=temp.next;
            len++;
        }
          if(n == len) return head.next;
        temp= head;
        for(int i=1; i<len-n;i++){
            temp=temp.next;
        }
         if(head.next== null) return null;
         if(temp.next==null){
            head.next=null;
            return head;
        }
        temp.next= temp.next.next;
        return head;
    }
}