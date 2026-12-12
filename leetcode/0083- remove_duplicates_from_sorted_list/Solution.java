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
    public ListNode deleteDuplicates(ListNode head) {
        // If the list is empty or only has one node, there are no duplicates
        if (head == null || head.next == null) {
            return head;
        }

        // Use a pointer to walk through the list
        ListNode current = head;

        // Keep going until we reach the end of the list
        while (current != null && current.next != null) {
            // If the current node and the next node have the same value...
            if (current.val == current.next.val) {
                // Skip the next node by linking directly to the one after it
                current.next = current.next.next;
            } else {
                // If they are different, it's safe to move forward
                current = current.next;
            }
        }

        return head;
    }
}
