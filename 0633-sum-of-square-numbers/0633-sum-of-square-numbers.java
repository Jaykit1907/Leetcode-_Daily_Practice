class Solution {
    public boolean judgeSquareSum(int c) {
        

        long right=(long)(Math.sqrt(c));
        long left=0;
        while(left<=right){
             long total=left*left+right*right;
             if(total==c){
                return true;
             }
            if(total<c){
                left++;
            }
            else{
                right--;
            }
        }

        return false;
    }
}