// Last updated: 12/7/2026, 11:22:27 AM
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
12    public ListNode reverseList(ListNode head) {
13        ListNode p=null;
14        ListNode next=null;
15        ListNode curr=head;
16        while(curr!=null){
17            next=curr.next;
18            curr.next=p;
19            p=curr;
20            curr=next;
21        }
22        return p;
23    }
24}