
import java.util.*;

class GFG {

    static int SumOfKsubArray(int[] arr, int N, int k) {

        int sum = 0;

        Deque<Integer> dqmax = new ArrayDeque<>();
        Deque<Integer> dqmin = new ArrayDeque<>();

        // Process first window
        for (int i = 0; i < k; i++) {

            while (!dqmax.isEmpty() &&
                   arr[dqmax.peekLast()] < arr[i]) {
                dqmax.pollLast();
            }

            while (!dqmin.isEmpty() &&
                   arr[dqmin.peekLast()] > arr[i]) {
                dqmin.pollLast();
            }

            dqmax.offerLast(i);
            dqmin.offerLast(i);
        }

        sum += arr[dqmax.peekFirst()] + arr[dqmin.peekFirst()];

        // Process remaining windows
        for (int i = k; i < N; i++) {

            // Remove expired indices
            while (!dqmax.isEmpty() && dqmax.peekFirst() <= i - k) {
                dqmax.pollFirst();
            }

            while (!dqmin.isEmpty() && dqmin.peekFirst() <= i - k) {
                dqmin.pollFirst();
            }

            // Maintain decreasing deque for maximum
            while (!dqmax.isEmpty() &&
                   arr[dqmax.peekLast()] < arr[i]) {
                dqmax.pollLast();
            }

            // Maintain increasing deque for minimum
            while (!dqmin.isEmpty() &&
                   arr[dqmin.peekLast()] > arr[i]) {
                dqmin.pollLast();
            }

            dqmax.offerLast(i);
            dqmin.offerLast(i);

            sum += arr[dqmax.peekFirst()] + arr[dqmin.peekFirst()];
        }

        return sum;
    }

    public static void main(String[] args) {

        int[] arr = {2, 5, -1, 7, -3, -1, -2};

        int N = arr.length;
        int k = 4;

        System.out.println(SumOfKsubArray(arr, N, k));
    }
}
