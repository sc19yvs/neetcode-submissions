class Solution {
    public boolean isValidSudoku(char[][] board) {
          Set<Character> validRow = new HashSet<>();
          Set<Character> validColumn = new HashSet<>();
          Set<Character> validGrid = new HashSet<>();
          int gridRow = 0;
          int gridColumn = 0;

          for (int i=0; i<9; i++) {

            validRow.clear();
            validColumn.clear();
            validGrid.clear();
            gridColumn = (i/3)*3;
            
            for(int j=0; j<9; j++) {

                char rowValue = board[i][j];
                char columnValue = board[j][i];
                char gridValue = board[gridRow][gridColumn];

                if (rowValue != '.') {
                    if (!validRow.add(rowValue)) {
                        return false;
                    }
                }

                if (columnValue != '.') {
                    if (!validColumn.add(columnValue)) {
                        return false;
                    }
                }

                if (gridValue != '.') {
                    if (!validGrid.add(gridValue)) {
                        return false;
                    }
                }

                if ((j+1)%3 == 0) {
                    gridRow++;
                    gridColumn = (i/3)*3;
                }

                else {
                    gridColumn++;
                }
            }

            if (gridRow >8) {
                gridRow = 0;
            }

          }
          return true;
    }
}
