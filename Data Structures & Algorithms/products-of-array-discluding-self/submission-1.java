class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] products = new int[nums.length];
        int[] finalProducts = new int[nums.length];

        products[0] = 1;
        for (int i=1; i<nums.length; i++) {
            products[i] = products[i-1] * nums[i-1];
        }

        finalProducts[nums.length-1] = 1;
        for (int j=nums.length-2; j>=0; j--) {
            finalProducts[j] = finalProducts[j+1] * nums[j+1];
            products[j] = products[j] * finalProducts[j];
        }

        return products;
    }


}  
