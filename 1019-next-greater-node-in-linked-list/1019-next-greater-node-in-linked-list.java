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

    private ListNode  reverse(ListNode head){
        
        ListNode curr=head;
        ListNode prev=null;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
            
        
        }
    return prev;
    }
    public int[] nextLargerNodes(ListNode head) {
        if(head==null || head.next==null)return new int[]{0};
        ListNode curr=head;
        int size=0;
        while(curr!=null){
          size++;
          curr=curr.next;
        }
       Stack<Integer>st=new Stack<>();
     ListNode temp=  reverse(head);
       int []arr=new int[size];
       int i=size-1;
       while(temp!=null){
        while(!st.isEmpty() && temp.val>= st.peek() ){
            st.pop();
        }
        if(st.isEmpty()){
            arr[i--]=0;
        }
        else{
            arr[i--]=st.peek();
        }
        st.push(temp.val);
        temp=temp.next;
       }
       return arr;
    }
}