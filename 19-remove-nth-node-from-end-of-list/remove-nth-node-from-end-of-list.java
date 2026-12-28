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
     int count = 1;
     ListNode temp = head ;
      int size = 0;
      while(temp != null){
        temp = temp.next ;
        size++;
      } 
       if (size == n) return head.next;
      temp = head ;
     int dif = size-n ;
     while(count != dif ){
      temp = temp.next ;
      count++;
     }   
     temp.next = temp.next.next ;
     return head ;
    }
}