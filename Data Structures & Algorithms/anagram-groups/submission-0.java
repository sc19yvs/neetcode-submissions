class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        String[] sortedStrs = new String[strs.length];
        Map<String, List<String>> mapOfStrings = new HashMap<>();




        for (int i=0; i<strs.length; i++) { //O(n)

            // sort string
            char[] charArray = strs[i].toCharArray();  //space O(k)
            Arrays.sort(charArray); //O(KlogK)
            String sortedString = new String(charArray);

            List<String> listOfIndexes = mapOfStrings.get(sortedString);    //space O(n)

            if (listOfIndexes != null) {
                listOfIndexes.add(strs[i]);
            }
            else {
                mapOfStrings.put(sortedString, new ArrayList<>(List.of(strs[i])));
            }
            
        }

        return new ArrayList<>(mapOfStrings.values());
        //time O(n.KlogK)
        //space O(n.k)
    
    }
}
