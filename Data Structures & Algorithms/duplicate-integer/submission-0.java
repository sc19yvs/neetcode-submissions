class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> onlyOnce = new HashSet<>();

        for (int num : nums) {
            if (onlyOnce.contains(num)){
                return true;
            }
            onlyOnce.add(num);
            
        }
        return false;
    }
}