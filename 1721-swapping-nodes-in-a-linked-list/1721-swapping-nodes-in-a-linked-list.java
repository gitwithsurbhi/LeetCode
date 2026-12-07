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
    public ListNode swapNodes(ListNode head, int k) {
        ArrayList<Integer>arr=new ArrayList<>();
        ListNode temp=head;
        while(temp!=null){
            arr.add(temp.val);
            temp=temp.next;
        }
        int a=arr.get(k-1);
        arr.set(k-1,arr.get(arr.size()-k));
        arr.set(arr.size()-k,a);
        temp=head;
        int i=0;
         while(temp!=null){
            temp.val=arr.get(i);
            temp=temp.next;
            i++;
        }
        return head;
    }

}