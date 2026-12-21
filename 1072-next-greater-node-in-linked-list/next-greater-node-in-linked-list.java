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
    public int[] nextLargerNodes(ListNode head) {
        Stack<Integer> stk = new Stack<>();
        ListNode cur = head;
        ListNode prev = null;
        int count = 0;
        while(cur != null){
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
            count++;
        }
        int[] res = new int[count];
        int idx = count - 1;
        while(prev != null){
            while(!stk.isEmpty() && stk.peek() <= prev.val){
                stk.pop();
            }
            res[idx--] = (stk.isEmpty()) ? 0 : stk.peek();
            stk.push(prev.val);
            prev = prev.next;
        }
        return res;
    }
}