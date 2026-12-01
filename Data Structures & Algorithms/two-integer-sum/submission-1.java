class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        Map<Integer, Integer> map = new HashMap<>();

        for (int i=0; i<nums.length; i++) {
            int complement = target - nums[i];
            Integer j = map.get(complement);
            if (j != null) {
              return new int[] {j,i};  
            }

            map.put(nums[i], i);
        }

        

        //O(n)

         throw new IllegalArgumentException("No solution");
    }
}
