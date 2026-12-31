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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null)
        return head;
        int l = 0;
        ListNode temp = head;
        while(temp!=null){
            l++;
            temp = temp.next;
        }
        for(int i = 1;i<=(k%l);i++){
            ListNode prev = null;
            ListNode current = head;
            while(current!=null&&current.next!=null){
                prev = current;
                current = current.next;
            }
            current.next = head;
            head = current;
            prev.next = null;
        }
        return head;
    }
}