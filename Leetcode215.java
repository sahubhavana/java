class Solution {
    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        int ans=0;
        int i=nums.length-1;
        while(k>0){
             ans=nums[i];
             i--;
             k--;
        }
        return ans;
    }
}
