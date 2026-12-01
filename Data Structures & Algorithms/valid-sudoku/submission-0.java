class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> validColumn = new HashSet<>();
        Set<Character> validRow = new HashSet<>();
        Set<Character> validGrid = new HashSet<>();
        int gridRow = 0;
        int gridColumn = 0;

        for (int i=0; i<9; i++) {
            validRow.clear();
            validColumn.clear();
            gridColumn = 0 + (i/3)*3;
            for (int j=0; j<9; j++) {
                
                if ((!validRow.add(board[i][j])) && (board[i][j] != '.')) {
                    return false;
                }
                if ((!validColumn.add(board[j][i]))&& (board[j][i] != '.')) {
                    return false;
                }
                
                if ((!validGrid.add(board[gridRow][gridColumn]))&& (board[gridRow][gridColumn] != '.')) {
                    return false;
                }

                if ((j+1)%3 == 0) {
                    gridRow++;
                    gridColumn = 0 + (i/3)*3;
                }

                else {
                    gridColumn++;
                }

            }

            validGrid.clear();
            
            if (gridRow > 8) {
                gridRow = 0;
            }
            

        }  

        return true;    
    }
}
