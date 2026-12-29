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
    public boolean isPalindrome(ListNode head) {
        ListNode temp = head ;
        ListNode rev = null ;
        ArrayList<Integer> copy = new ArrayList<>();
        
        while(temp != null){
            copy.add(temp.val);
            ListNode empty = temp.next ;
            temp.next = rev ;
            rev = temp ;
            temp = empty ;
        }
       
     for(int i = 0 ;i<copy.size(); i++){
        if(copy.get(i) == rev.val){
         rev = rev.next ;
        }
        else return false  ;
     }
        return true ;
    }
}