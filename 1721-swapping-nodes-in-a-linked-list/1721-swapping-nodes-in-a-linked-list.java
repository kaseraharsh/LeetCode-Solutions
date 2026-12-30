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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode slow= head;
        for(int i=0;i<k-1;i++) slow=slow.next;
        ListNode temp= head;
        int len=0;
        while(temp!=null){
            len++;
            temp=temp.next;
        }
        ListNode fast= head;
        for(int i=0;i<len-k;i++){
            fast=fast.next;

        }
        int a= slow.val;
        slow.val = fast.val;
        fast.val = a;
        return head;
       
        
    }
}