// Last updated: 23/12/2026, 11:51:04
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
12    public ListNode mergeNodes(ListNode head) {
13        ListNode curr = head.next;
14        ListNode result = head;
15        int sum = 0;
16        while(curr != null) {
17            if(curr.val == 0) {
18                result.val = sum;
19                result.next = curr.next;
20                result = result.next;
21                sum = 0;
22            }
23            else {
24                sum += curr.val;
25            }
26            curr = curr.next;
27        }
28        return head;
29    }
30}