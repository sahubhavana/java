
class Solution {
    public List<String> summaryRanges(int[] nums) {

        ArrayList<String> l = new ArrayList<>();

        int start = 0;

        for (int i = 0; i < nums.length; i++) {

            if (i == nums.length - 1 ||
                (long)nums[i] + 1 != nums[i+1]) {

                if (start == i) {
                    l.add(String.valueOf(nums[i]));
                }
                else {
                    l.add(nums[start] + "->" + nums[i]);
                }

                start = i + 1;
            }
        }

        return l;
    }
}
