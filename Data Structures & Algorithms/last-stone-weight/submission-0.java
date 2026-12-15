class Solution {
    public int lastStoneWeight(int[] stones) {
       // at each step
       // if second is equal to first, poll both
       // if second is less, first and second are polled, and offer y-x
       // so either way we poll both, in first we don't offer anything in second we offer replacement
       // keep going till size > 1
       // return pop or 0 if size is 0
       PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
       for (int stone : stones) {
        maxHeap.offer(stone);
       }
       while (maxHeap.size() > 1) {
        int first = maxHeap.poll();
        int second = maxHeap.poll();
        if (first == second) {
            // do nothing
            continue;
        }
        if (first > second) {
            maxHeap.offer(first - second);
        }
       }

       if (maxHeap.size() == 0) return 0;

       return maxHeap.poll();
    }
}
