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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Create a fake starting node (dummy) to easily build the new list
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;

        // Keep picking the smaller node until one of the lists runs out
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                current.next = list1; // Attach the smaller node
                list1 = list1.next;   // Move forward in list1
            } else {
                current.next = list2; // Attach the smaller node
                list2 = list2.next;   // Move forward in list2
            }
            current = current.next;   // Move our pointer forward
        }

        // If one list is empty, just attach the rest of the other list
        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        // The actual merged list starts right after the dummy node
        return dummy.next;
    }
}
