class Solution {
    public int maximumCount(int[] nums) {
        int pc=0;
        int nc=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nc++;
            }
            if(nums[i]>0){
                pc++;
            }
        }
        int x=Math.max(pc,nc);
        return x;
    }
}
