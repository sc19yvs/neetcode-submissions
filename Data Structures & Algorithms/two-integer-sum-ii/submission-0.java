class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int end = numbers.length-1;
        int start = 0;
        int[] index = new int[2];
        
        while (start < end) {

            if (numbers[start] + numbers[end] == target) {
                index[0] = start+1;
                index[1] = end+1;
                return index;
            }

            else if (numbers[start] + numbers[end] > target) {
                end--;
            }

            else if (numbers[start] + numbers[end] < target) {
                start++;
            }

        }

        

        return index;
    }
}
