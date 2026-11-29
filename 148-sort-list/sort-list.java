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
    public ListNode sortList(ListNode head) {
        int length=0;
        ListNode temp=head;
        while(temp!=null)
        {
            length++;
            temp=temp.next;
        }

        int ar[]=new int[length];
        int i=0;

        temp=head;
        while(temp!=null)
        {
            ar[i++]=temp.val;
            temp=temp.next;
        }

        Arrays.sort(ar);
        
        temp=head;
        i=0;
        while(temp!=null)
        {
            temp.val=ar[i++];
            temp=temp.next;
        }

        return head;
    }
}