class Solution {

    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0; i<nums.length; i++) {
            if (i>0) {
                if (nums[i] == nums[i-1]) continue;
            }

            int start = i + 1;
            int end = nums.length - 1;

            // find all possible pairs for this one number
            while (start < end) {
                int sum = nums[i] + nums[start] + nums[end];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i],nums[start],nums[end]));
                    start++;
                    end--;
                    //what if duplicates on both sides?
                    //keep incrementing start to skip past 
                    while (nums[start] == nums[start - 1] && start < end) start ++;
                }
                // sum less than total in a sorted.. so increment..
                else if (sum < 0) {
                    start++;
                }
                else {
                    end--;
                }
            }
       
       
        } 
    
        return result;
    }


}
