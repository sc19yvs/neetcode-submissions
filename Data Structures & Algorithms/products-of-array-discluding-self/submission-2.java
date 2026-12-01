class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] products = new int[nums.length];
        int[] finalProducts = new int[nums.length];

        products[0] = 1;
        for (int i=1; i<nums.length; i++) {
            products[i] = products[i-1] * nums[i-1];
        }

        int suffix = 1;
        for (int j=nums.length-1; j>=0; j--) {
            products[j] = products[j] * suffix;
            suffix = suffix * nums[j];
        }

        return products;
    }


}  
