class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for (String str : strs) {
            sb.append(str.length()).append('#').append(str);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> output = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            String num = str.substring(i, str.indexOf('#', i));
            int numDigits = num.length();
            int size = Integer.parseInt(num);
            int bound = i+numDigits+1;
            String substring = str.substring(bound, bound+size);
            output.add(substring);
            i = bound + size;
        }

        return output;
    }
}
