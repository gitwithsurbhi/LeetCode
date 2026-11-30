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
    public int getDecimalValue(ListNode head) {
    //  StringBuilder st=new StringBuilder();
    int ans=0;
    while(head!=null){
        // st.append(head.val);
        ans=ans<<1 | head.val;
        head=head.next;
    }  
    // int pow=1;
    // int sum=0;
    // for(int i=st.length()-1;i>=0;i--){
    //    sum=sum+ pow*(st.charAt(i)-'0');
    //     pow*=2;
        
    // } 
    // return sum;
    return ans;
    }
}