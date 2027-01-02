class Solution {
    public void nextPermutation(int[] nums) {
        // Your code goes here
        int idx=-1;
        ///// first find a small element index
        for(int i=nums.length-1;i>0;i--){

            if(nums[i-1]<nums[i]){
                
               idx=i-1;
               break;
            }
        }

        ////now swap a element 

        int swapidx=idx;
        if(idx != -1) {
            for(int i = nums.length-1; i > idx; i--) {
                if(nums[i] > nums[idx]) {

                    int temp = nums[idx];
                    nums[idx] = nums[i];
                    nums[i] = temp;

                    break;
                }
            }
        }

        /// then reverse
        int left=idx+1;
        int right=nums.length-1;
       
            while(left<right){
                int temp=nums[left];
                nums[left]=nums[right];
                nums[right]=temp;

                left++;
                right--;
            }
        }

         
    }
