import java.util.ArrayList;
import java.util.List;

/**
 * Definition for singly-linked list.
 */
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class Solution {

    /**
     * Returns all unique node values from a linked list that may contain a cycle.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1) (excluding the returned list)
     */
    public List<Integer> traverseCycle(ListNode head) {

        List<Integer> result = new ArrayList<>();

        if (head == null) {
            return result;
        }

        ListNode slow = head;
        ListNode fast = head;
        boolean hasCycle = false;

        // Detect cycle using Floyd's Algorithm
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                hasCycle = true;
                break;
            }
        }

        // No cycle
        if (!hasCycle) {

            ListNode current = head;

            while (current != null) {
                result.add(current.val);
                current = current.next;
            }

            return result;
        }

        // Find the starting node of the cycle
        slow = head;

        while (slow != fast) {
            slow = slow.next;
            fast = fast.next;
        }

        ListNode cycleStart = slow;

        // Traverse nodes before the cycle
        ListNode current = head;

        while (current != cycleStart) {
            result.add(current.val);
            current = current.next;
        }

        // Traverse the cycle exactly once
        current = cycleStart;

        do {
            result.add(current.val);
            current = current.next;
        } while (current != cycleStart);

        return result;
    }

    // Sample Driver Code
    public static void main(String[] args) {

        ListNode head = new ListNode(2);
        head.next = new ListNode(5);
        head.next.next = new ListNode(7);
        head.next.next.next = new ListNode(8);
        head.next.next.next.next = new ListNode(10);

        // Create a cycle: 10 -> 2
        head.next.next.next.next.next = head;

        Solution solution = new Solution();

        List<Integer> answer = solution.traverseCycle(head);

        System.out.println(answer);
    }
}