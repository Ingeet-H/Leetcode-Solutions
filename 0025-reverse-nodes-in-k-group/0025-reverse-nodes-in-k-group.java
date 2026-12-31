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
        if(k<1||head==null){
            return head;
        }
        ListNode current = head;
        ListNode prev = null;
        while(true){
             ListNode check = current;
             int count = 0;
            while(check != null && count < k){
                check = check.next;
                count++;
            }
            if(count < k){
                break;
            }
            ListNode last = prev;
            ListNode newEnd = current; 
            //reverse
            ListNode next = current.next;
            for(int i = 0;current!=null&&i<k;i++){
                current.next = prev; 
                prev = current;
                current = next;
                if(next!=null){
                    next = next.next;
                }
            }
            if(last!=null){
                last.next = prev;
            }
            else{
                head = prev;
            }
            newEnd.next = current;

            prev = newEnd;
        }
        return head;
    }
}