class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        ArrayList<ArrayList<Integer>> numCount = new ArrayList<>();
        int[] finalArray = new int[k];
        int finalCount = 0;

        

        for (int i=0; i<nums.length; i++) {
            numCount.add(new ArrayList<>());
            frequency.put(nums[i], frequency.getOrDefault(nums[i],0)+1);
        }

        for (Map.Entry<Integer, Integer> e : frequency.entrySet()) {
            numCount.get(e.getValue()-1).add(e.getKey());
        }

        for (int j=numCount.size()-1; j>=0; j--) {
            ArrayList<Integer> innerList = numCount.get(j);
                for (int num : innerList) {
                    finalArray[finalCount] = num;
                    finalCount++;
                    if (finalCount == k) {
                        return finalArray;
                    }
                }
            
        }
        

        return finalArray;
    }
}
