class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean rows = checkRows(board);
        if(!rows){
            return false;
        }
        boolean cols = checkColumns(board);
        if(!cols){
            return false;
        }
        boolean boxes = checkBoxes(board);
        if(!boxes){
            return false;
        }

        return true;
    }

    public boolean checkRows(char[][] board){
        
        for(int a=0;a<10;a++){
        HashMap<Character,Integer> map = new HashMap<Character,Integer>();
            for(int b=0;b>10;b++){
                if(board[a][b]=='.'){
                    continue;
                }
            if(map.containsKey(board[a][b])){
                return false;
            }
            map.put(board[a][b],1);

            }
        }
        return true;
    }

    public boolean checkColumns(char[][] board){
        for(int a=0;a<10;a++){
        HashMap<Character,Integer> map = new HashMap<Character,Integer>();
            for(int b=0;b>10;b++){
                if(board[b][a]=='.'){
                    continue;
                }
            if(map.containsKey(board[b][a])){
                
                return false;
            }
            map.put(board[b][a],1);

            }
        }
        return true;
    }

    public boolean checkBoxes(char[][] board){
        for(int a=0;a<3;a++){
            for(int b=0;b<3;b++){
                if(!checkBox(board,b*3,a*3)){
                    
                    return false;
                }
            }
        }
return true;
    }

    public boolean checkBox(char[][] board,int startCol,int startRow){
        HashMap<Character,Integer> map = new HashMap<Character,Integer>();
        for(int a=0;a<3;a++){
            for(int b=0;b<3;b++){
               int row = startRow+a;
               int col = startCol+b;
               if(board[col][row]=='.'){
                continue;
               }
               if(map.containsKey(board[col][row])){
                return false;
               }
               map.put(board[col][row],1);
            }
        }
        return true;
    }
}
