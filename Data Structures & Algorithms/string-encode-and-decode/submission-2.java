class Solution {

    public String encode(List<String> strs) {
        StringBuilder output = new StringBuilder();
        for (String str : strs) {
            output.append(str.length()).append('#').append(str);
        }

        return output.toString();
    }

    public List<String> decode(String str) {
        List<String> outputList = new ArrayList<String>();
        int i=0;
        while (i<str.length()) {
            String num = str.substring(i, str.indexOf('#', i));
            int size = Integer.parseInt(num);
            String substring = str.substring(i+num.length()+1, i+num.length()+1+size);
            outputList.add(substring);
            i=i+num.length()+1+size;
        }
        return outputList;
    }
}
