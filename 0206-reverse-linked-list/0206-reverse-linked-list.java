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
    public ListNode reverseList(ListNode head) {
        ListNode head2 = null;
        ListNode tail = null;
        ListNode temp = head;
        ArrayList<Integer> alist = new ArrayList<>();
        while(temp!=null){
            // ListNode t = new ListNode(temp.val);
            // if(head2 == null){
            //     head2 = tail = t;
            //     temp = temp.next;
            //     continue;
            // }
            // tail.next = t;
            // tail = t;
            alist.add(temp.val);
            temp = temp.next;
        }
        Collections.reverse(alist);
            for(int i=0;i<alist.size();i++){
            ListNode t = new ListNode(alist.get(i));
             if(head2 == null){
                head2 = tail = t;
                continue;
            }
            tail.next = t;
            tail = t;

        }
        return head2;
    }
}