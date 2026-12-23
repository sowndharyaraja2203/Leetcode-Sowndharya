// Last updated: 23/12/2026, 11:36:52
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode removeNodes(ListNode head) {
13        if(head == null || head.next == null) {
14            return head;
15        }
16        ListNode nextNode = removeNodes(head.next);
17        if(head.val < nextNode.val) {
18            return nextNode;
19        }
20        head.next = nextNode;
21        return head;
22    }
23}