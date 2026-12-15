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
    int length(ListNode head){
        ListNode temp = head;
        int n = 0;
        while(temp != null){
        n++;
        temp = temp.next;
        }
        return n;
    }
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next == null) return head;
        int len = length(head);
        k = k%len;
        if(k == 0) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = head;
        ListNode slow = dummy;
        while(k-- > 0){
        if(fast == null) fast = head;
        fast = fast.next;
        }
        while(fast != null){
        fast = fast.next;
        slow = slow.next;
        }
        ListNode nn = slow.next;
        slow.next = null;
        ListNode temp = nn;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = dummy.next;
        return nn;
    }
}