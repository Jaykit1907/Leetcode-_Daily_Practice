class Solution {
    public boolean canJump(int[] nums) {
        
        int last=nums.length-1;
        for(int i=nums.length-2;i>=0;i--){
            int pos=nums[i]+i;
            if(pos>=last)
                last=i;
        }
        return last==0;
    }
}