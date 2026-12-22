class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer>st=new Stack<>();
        for(int n:asteroids){
            if(n>0){
                st.push(n);
            }
            else{
              while(!st.isEmpty() && st.peek()>0 && st.peek()<Math.abs(n)){
                st.pop();
               }
            
              if(!st.isEmpty() && st.peek()==Math.abs(n)){
                st.pop();
                }
            else if(st.isEmpty() || st.peek()<0){
                st.push(n);
            }
            }
          
           
        }
        int []arr=new int[st.size()];
       int  i=arr.length-1;
        while(!st.isEmpty()){
            arr[i--]=st.pop();
        }
        return arr;
    }
}