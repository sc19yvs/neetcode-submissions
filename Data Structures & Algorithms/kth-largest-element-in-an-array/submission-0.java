class Solution {
    public int findKthLargest(int[] nums, int k) {
        // {2,3,1,1,5,5,4}, k=3
        // heap : {4,5,5}
        // use heap of size k
        PriorityQueue<Integer> numbers = new PriorityQueue<>();
        
        for (int i=0; i<nums.length; i++) {
            if (i < k) {
                numbers.offer(nums[i]);
            }
            else {
                int top = numbers.peek();
                if (nums[i] > top) {
                    numbers.poll();
                    numbers.offer(nums[i]);
                }
            }
        }

        if (numbers.isEmpty()) return 0;

        return numbers.poll();
    }
}
