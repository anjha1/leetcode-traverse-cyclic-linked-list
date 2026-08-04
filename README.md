# Traverse a Cyclic Linked List

## Problem Statement

You are given the `head` of a singly linked list that may contain a cycle.

Do not modify the linked list.

Return the values of all unique nodes in the order they are visited starting from the head.

If the linked list does not contain a cycle, return all node values until the end of the list.

If the linked list contains a cycle, each node should appear exactly once in the returned list. Your solution must avoid entering an infinite loop.

---

## Example 1

![Example 1](images/example1.png)

**Input**

```text
head = [2,5,7,8,10], pos = 0
```

**Output**

```text
[2,5,7,8,10]
```

**Explanation**

The last node points back to the first node. Return every unique node exactly once.

---

## Example 2

![Example 2](images/example2.png)

**Input**

```text
head = [1,2,3,4,5], pos = 1
```

**Output**

```text
[1,2,3,4,5]
```

**Explanation**

The last node points back to the node with value `2`. Return every unique node exactly once.

---

## Example 3

![Example 3](images/example3.png)

**Input**

```text
head = [1,2,3], pos = -1
```

**Output**

```text
[1,2,3]
```

**Explanation**

There is no cycle in the linked list. Return all node values.

---

## Constraints

- The number of nodes is in the range `[1, 10^5]`.
- `-10^9 <= Node.val <= 10^9`
- `pos` is `-1` if there is no cycle. Otherwise, `pos` represents the index of the node that the tail connects to.

> **Note:** The parameter `pos` is used only to describe the linked list in the examples. It is **not** passed to your function.

---

## Follow-up

Can you solve it in **O(n)** time and **O(1)** extra space?

---

## Function Signature

### Java

```java
class Solution {
    public List<Integer> traverseCycle(ListNode head) {

    }
}
```

### C++

```cpp
class Solution {
public:
    vector<int> traverseCycle(ListNode* head) {

    }
};
```

### Python

```python
class Solution:
    def traverseCycle(self, head):
        pass
```

---

## Expected Complexity

- **Time Complexity:** `O(n)`
- **Auxiliary Space:** `O(1)`

---

## Hint

- Detect whether a cycle exists.
- Find the starting node of the cycle.
- Traverse the linked list without revisiting any node.
- Return all unique node values in traversal order.