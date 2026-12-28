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
        ListNode odddummy =  new ListNode(0);
        ListNode evendummy= new ListNode(0);
        ListNode odd = odddummy ;
        ListNode even= evendummy ;
        ListNode temp = head ;
        int sum = 1;
        while(temp != null){
            if(sum %2 != 0){
              odd.next=temp;
              odd = temp ;
            }
            else{
                even.next = temp ; 
                even = temp; 
            }
               sum++;
                temp = temp.next ; 
        }
        even.next =null;
        odd.next = evendummy.next ;
        return odddummy.next;
    }
}