import java.util.PriorityQueue;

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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap = new PriorityQueue<>(
            (a,b) -> Integer.compare(a.val, b.val)
        );
        for(ListNode current : lists){
            if(current != null)
                heap.offer(current);
        }
        ListNode newHead = new ListNode();
        ListNode head = newHead;
        while(!heap.isEmpty()){
            ListNode min = heap.poll();
            if(min.next != null)
                heap.add(min.next);
            newHead.next = min;
            newHead = newHead.next;
        }
        return head.next;
    }
}