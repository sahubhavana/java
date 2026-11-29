class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;

        int[] a = new int[n];
        Arrays.fill(a, 0);

        ArrayList<Integer> l = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = i + 1; j < n; j++) {
                if (nums[i] > nums[j]) {
                    count++;
                }
            }

            a[i] = count;
        }

        for (int i = 0; i < n; i++) {
            l.add(a[i]);
        }

        return l;
    }
}
