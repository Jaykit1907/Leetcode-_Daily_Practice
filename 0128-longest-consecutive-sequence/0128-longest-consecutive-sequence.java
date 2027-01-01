class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int count=0;
        int max=0;
        for(int val:set){

            if(!set.contains(val-1)){
                 count=1;
                int curr=val;
                while(set.contains(curr+1)){
                    count++;
                    curr=curr+1;
                }
                max=Math.max(max,count);

            }
        }
        return max;
    }
}