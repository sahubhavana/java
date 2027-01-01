class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        ArrayList<Integer>l=new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > n / 3 && !l.contains(num)) {
               
                l.add(num);
            }
        }
        return l;
    }
}
