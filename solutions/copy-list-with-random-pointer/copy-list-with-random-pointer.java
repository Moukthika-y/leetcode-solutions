/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

import java.util.HashMap;
import java.util.Map;

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        Map<Node, Node> cloneMap = new HashMap<>();
        Node curr = head;

        // Pass 1: Create a copy of every node and store original -> copy
        while (curr != null) {
            cloneMap.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // Pass 2: Assign next and random pointers using the map
        curr = head;
        while (curr != null) {
            Node copy = cloneMap.get(curr);
            copy.next = cloneMap.get(curr.next);
            copy.random = cloneMap.get(curr.random);
            curr = curr.next;
        }

        return cloneMap.get(head);
    }
}