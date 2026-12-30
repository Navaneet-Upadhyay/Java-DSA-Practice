package BackTracking;

public class nQueens {
    public static int count = 0; 
    public static void printBoard(char board[][]){
        System.out.println("---------------");
        int n = board.length;
        for( int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println(); 
        }
    }
    public static boolean isSafe(char board[][],int row,int col){
        // vertical top
        for (int i=row-1;i>=0;i--){
            if(board[i][col]=='Q')  return false;   
        }
        // diagonal left top
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if (board[i][j] == 'Q')
                return false;
        }
        // diagonal right top
        for (int i = row - 1, j = col + 1; i >= 0 && j<board.length; i--, j++) {
            if (board[i][j] == 'Q')
                return false;
        }
        return true;
    }
    public static void place(char board[][],int row){
        if(row==board.length){
            count++;
            printBoard(board);;
            return ;
        }
        for (int j=0;j<board.length;j++){
            if(isSafe(board, row, j)){
                board[row][j] = 'Q';
                place(board, row + 1);
                board[row][j] = 'X';
            }
        }
    }
    public static void main(String[] args) {
        int n=5;
        char board [] [] = new char[n][n];

        for (int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='X';
            }
        }
        place(board, 0);
        
        System.out.println(count);
    }
}
