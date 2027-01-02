class Solution {
    public int majorityElement(int[] nums) {

        int cand=nums[0];
        int point=1;
        for(int i=1;i<nums.length;i++){
            if(point==0){
                cand=nums[i];
                point=1;
            }
            else if(cand==nums[i]){
                point++;
            }
            else{
                point--;
            }
        }
        return cand;
    }
}