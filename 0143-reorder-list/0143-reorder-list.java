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
    private int lengthOfNode(ListNode head){
        ListNode temp = head;
        int l = 0;
        while(temp != null){
            l++;
            temp = temp.next;
        }
        return l;
    }
    public void reorderList(ListNode head) {
        if(head == null) return;
        int l = lengthOfNode(head);
        Stack<ListNode> s = new Stack<>();
        ListNode temp = head;
        int idx = l/2;
        if(l%2 == 1){
            idx++;
        }
        for(int i=1;i<idx;i++){
            temp = temp.next;
        }
        ListNode sec = temp.next;
        temp.next = null;
        while(sec != null){
            s.push(sec);
            sec = sec.next;
        }
        temp = head;
        while(!s.isEmpty() && temp != null){
            sec = s.pop();
            sec.next = temp.next;
            temp.next = sec;
            temp = sec.next;
        }
    }
}