class Solution {

    static void rotate(int arr[]){
        int end=arr.length-1;
        int start=0;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
       
    }
static void transpose(int arr[][]){
    int n=arr[0].length;
    for(int i=0;i<n;i++){
        for(int j=i;j<n;j++){
            int temp=arr[i][j];
            arr[i][j]=arr[j][i];
            arr[j][i]=temp;
        }
    }
}
    public void rotate(int[][] matrix) {
        transpose(matrix);
        for(int i=0;i<matrix.length;i++){
                rotate(matrix[i]);
        }
        
    }
}