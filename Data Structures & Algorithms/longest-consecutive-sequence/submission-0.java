class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> singles = new HashSet<>();
        Set<Integer> seen = new HashSet<>();

        int best = 1;
        int current = 1;

        if (nums.length == 0) return 0;

        for (int i=0; i<nums.length; i++) {
            singles.add(nums[i]);
        }

        for (int num : singles) {
            current = 1;
            if (!seen.contains(num)) {
                int next = num+1;
                while (singles.contains(next)) {
                    seen.add(next);
                    current++;
                    next++;
                }
                int prev = num-1;
                while (singles.contains(prev)) {
                    seen.add(prev);
                    current++;
                    prev--;
                }
            }
            if (current > best) {
                best = current;
            }
        }


        return best;

    }
}
