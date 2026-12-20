class Solution {
    public void swap(int mat[][],int i,int j,int x,int y){
        int temp=mat[i][j];
        mat[i][j]=mat[x][y];
        mat[x][y]=temp;
    }
    public void rotate(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix[0].length;j++){
                swap(matrix,i,j,j,i);
            }
        }
        for(int i=0;i<matrix.length;i++){
            int left=0;
            int right=matrix.length-1;
            while(left<right){
                swap(matrix,i,left,i,right);
                left++;
                right--;
            }
        }
    }

}