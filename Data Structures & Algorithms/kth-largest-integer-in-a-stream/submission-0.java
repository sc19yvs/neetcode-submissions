class KthLargest {

    int k;
    PriorityQueue<Integer> heap = new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        this.k = k;
        for (int i=0; i<nums.length; i++) {
            if (i >= k) {
                // only add if it's bigger
                if (nums[i] > heap.peek()) {
                    heap.poll();
                    heap.offer(nums[i]);
                }
            }
            else heap.offer(nums[i]);
        }
    }
    
    public int add(int val) {
        if (heap.size() < k) {
            heap.offer(val);
        }
        else if (val > heap.peek()) {
            heap.poll();
            heap.offer(val);
        }
        return heap.peek();
    }
}
