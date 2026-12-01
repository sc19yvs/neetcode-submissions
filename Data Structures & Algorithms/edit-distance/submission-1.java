class Solution {

    private Integer[][] memo;



    public int minDistance(String word1, String word2) {
        memo = new Integer[word1.length()+1][word2.length()+1];
        return solve(word1, word2, word1.length(), word2.length());
    }

    private int solve(String w1, String w2, int i, int j) {
        if (i == 0) return j;
        if (j == 0) return i;

        if (memo[i][j] != null) return memo[i][j];

        if (w1.charAt(i-1) == w2.charAt(j-1)) {
            memo[i][j] = solve(w1, w2, i-1, j-1);
        }
        else {
            memo[i][j] = 1 + Math.min(solve(w1, w2, i-1, j-1), Math.min(solve(w1, w2, i, j-1), solve(w1, w2, i-1, j)));
        }
        
        return memo[i][j];
    }
}
