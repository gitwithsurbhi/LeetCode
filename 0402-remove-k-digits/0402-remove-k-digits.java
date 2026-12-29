class Solution {
    public String removeKdigits(String num, int k) {
        if(k==num.length())return "0";
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<num.length();i++){
            while(!st.isEmpty() && num.charAt(i)-'0' < st.peek() && k>0){
                st.pop();
                 k--;
            }
            st.push(num.charAt(i)-'0');

        }
        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }


        while(ans.length()!=0 && ans.charAt(ans.length()-1)=='0'){
            ans.deleteCharAt(ans.length()-1);
        }
        if(ans.length()==0)return "0";
         
    return ans.reverse()
                .toString();
    }
}