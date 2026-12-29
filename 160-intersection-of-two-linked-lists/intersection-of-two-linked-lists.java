/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode copyA = headA ;
        ListNode copyB = headB;
        while(copyA != null){
             copyB = headB;
            while(copyB != null){
                if(copyA == copyB){
                   return copyA;
                }
                copyB= copyB.next;
            }
            copyA=copyA.next ;
        }
        return null;
    }
}