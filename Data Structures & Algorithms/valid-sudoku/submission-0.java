class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            HashSet<Character>set=new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[i][j]!='.'){
                    if(!set.add(board[i][j])){
                        return false;
                    }
                }
            }
        }
        for(int i=0;i<9;i++){
            HashSet<Character>set=new HashSet<>();
            for(int j=0;j<9;j++){
                if(board[j][i]!='.'){
                    if(!set.add(board[j][i])){
                        return false;
                    }
                }
            }
        }
        for(int i = 0; i < 9; i += 3) {
            for(int j = 0; j < 9; j += 3) {
                HashSet<Character> set = new HashSet<>();
                for(int r = i; r < i + 3; r++) {
                    for(int c = j; c < j + 3; c++) {
                        if(board[r][c] != '.') {
                            if(!set.add(board[r][c])) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
