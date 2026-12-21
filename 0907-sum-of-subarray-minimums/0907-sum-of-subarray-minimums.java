class Solution {
    public int[] nse(int []arr){
        int ans[]=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?arr.length:st.peek();
            st.push(i);

        }
        return ans;
    }
     public int[] pse(int []arr){
        int ans[]=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?-1:st.peek();
            st.push(i);

        }
        return ans;
    }

    public int sumSubarrayMins(int[] arr) {
       int mod=1000000007;
       int []nse=nse(arr);
       int []pse=pse(arr);
       long total=0;
       for(int i=0;i<arr.length;i++){
        long left=i-pse[i];
        long right=nse[i]-i;
        total=(total+ left*right*arr[i])%mod;
        }
    return (int)total;
    }
}