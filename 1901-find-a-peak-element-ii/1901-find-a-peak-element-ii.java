class Solution {
    public int maxInd(int[][] mat,int col){
        int max=-1;
        int idx=-1;
        for(int i=0;i<mat.length;i++){
            if(max < mat[i][col]){
                max=mat[i][col];
                idx=i;
            }
        }
        return idx;
    }
    public int[] findPeakGrid(int[][] mat) {
      int []ans=new int[2]; 
      int n=mat[0].length;
      int low=0;
      int high=n-1;
      while(low<=high){
        int mid=low+(high-low)/2;
        int max=maxInd(mat,mid);
        int left=mid-1>=0?mat[max][mid-1]:-1;
        int right=mid+1<n?mat[max][mid+1]:-1;
        if(mat[max][mid]>left && mat[max][mid]>right)return new int[]{max,mid};
        if(mat[max][mid]<left){
            high=mid-1;
        }
        else{
            low=mid+1;
        }
      }
      return new int[]{-1,-1} ;
    }
}