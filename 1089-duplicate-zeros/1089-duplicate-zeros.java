class Solution {
    public void duplicateZeros(int[] arr) {
        int ans[]=new int[arr.length];
        int count=0;
        int i=0;
        while(i<arr.length && count<arr.length){

            if(arr[i]!=0){
                ans[count]=arr[i];
                count++;
                i++;
            }
            else{
                ans[count]=0;
                count++;
                if(count<arr.length){
                    ans[count]=0;
                    count++;
                }
                i++;
            }

        }
        

        for(int k=0;k<arr.length;k++){
            arr[k]=ans[k];
        }
    }
}