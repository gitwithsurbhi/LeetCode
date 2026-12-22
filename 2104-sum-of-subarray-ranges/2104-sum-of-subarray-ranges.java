class Solution {
    public int[] nse(int []arr){
        int []ans=new int[arr.length];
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
    public int[] nge(int []arr){
        int []ans=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()]<=arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?arr.length:st.peek();
            st.push(i);
        }
        return ans;
    }
    public int[] pse(int []arr){
        int []ans=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=0; i< arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return ans;
    }
    public int[] pge(int []arr){
        int []ans=new int[arr.length];
        Stack<Integer>st=new Stack<>();
        for(int i=0; i<arr.length;i++){
            while(!st.isEmpty() && arr[st.peek()]<arr[i]){
                st.pop();
            }
            ans[i]=st.isEmpty()?-1:st.peek();
            st.push(i);
        }
        return ans;
    }
    public long subArrayRanges(int[] nums) {
    
    long largest=0;
    long smallest=0;
    int []nse=nse(nums);
    int []pse=pse(nums);
    int []nge=nge(nums);
    int []pge=pge(nums);
    for(int i=0;i<nums.length;i++){
     long leftL=i-pge[i];
     long rightL=nge[i]-i;
     largest+=(leftL*rightL*nums[i]);
     long leftS=i-pse[i];
     long rightS=nse[i]-i;
     smallest+=(leftS*rightS*nums[i]);
    }
     return largest-smallest;
    }
}