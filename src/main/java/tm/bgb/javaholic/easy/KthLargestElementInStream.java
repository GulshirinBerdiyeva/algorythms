package tm.bgb.javaholic.easy;

import java.util.PriorityQueue;
import java.util.stream.IntStream;

import static java.util.Objects.requireNonNull;

public class KthLargestElementInStream {

    static void main() {
        var kthLargest = new KthLargest(3, new int[]{4, 5, 8, 2});

        IntStream.of(3, 5, 10, 9, 4)
                .forEach(v -> System.out.println(kthLargest.add(v)));
    }

    // note: option 1
    // time complexity: O(n*log(k))
    // space complexity: O(k)
    static class KthLargest {

        private final int k;
        private final PriorityQueue<Integer> queue;

        public KthLargest(int k, int[] nums) {
            requireNonNull(nums);
            this.k = k > 0 ? k : 1;
            this.queue = new PriorityQueue<>(this.k);

            for (int num : nums) {
                addIfNotLessThanQueueHead(num);
            }
        }

        private void addIfNotLessThanQueueHead(int val) {
            if (queue.isEmpty()
                    || queue.size() < k) {
                queue.add(val);
            } else if (val >= queue.peek()) {
                queue.poll();
                queue.add(val);
            }
        }

        // time complexity: O(log(k))
        public int add(int val) {
            addIfNotLessThanQueueHead(val);
            return queue.peek();
        }

    }

}