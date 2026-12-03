
class Solution {
    static List<Integer> firstNegInt(int arr[], int k) {

        ArrayList<Integer> list = new ArrayList<>();
        Deque<Integer> dq = new ArrayDeque<>();

        // First window
        for(int i = 0; i < k; i++) {
            if(arr[i] < 0) {
                dq.offerLast(i);
            }
        }

        // Store answer for first window
        list.add(dq.isEmpty() ? 0 : arr[dq.peekFirst()]);

        // Remaining windows
        for(int i = k; i < arr.length; i++) {

            // Remove expired index
            while(!dq.isEmpty() && dq.peekFirst() <= i-k) {
                dq.pollFirst();
            }

            // Add current negative element
            if(arr[i] < 0) {
                dq.offerLast(i);
            }

            // Store answer
            list.add(dq.isEmpty() ? 0 : arr[dq.peekFirst()]);
        }

        return list;
    }
}
