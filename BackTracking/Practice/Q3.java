package BackTracking.Practice;

/*
Knight’s Tour
Given a N*N board with the Knight placed on the first block of an empty board. Moving
according to the rules of chess, knights must visit each square exactly once. Print the order of
each cell in which they are visited.
Sample Input 1 : N = 8
Sample Output 1 :
0 59 38 33 30 17 8 63
37 34 31 60 9 62 29 16
58 1 36 39 32 27 18 7
35 48 41 26 61 10 15 28
42 57 2 49 40 23 6 19
47 50 45 54 25 20 11 14
56 43 52 3 22 13 24 5
51 46 55 44 53 4 21 12
*/
public class Q3 {
    public static void display(int board[][]){
        System.out.println("-----------------------------");
        for (int i=0;i<board.length;i++){
            for (int j=0;j<board.length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static boolean Moves(int[][]board,int row,int col,boolean[][] placed,int count){
        
        if (row < 0 || col < 0 || row >= board.length || col >= board.length) {
            return false;
        }

        if(placed[row][col]==true){
            return false ;
        }
        
        // KAAM
        placed[row][col]=true;
        board[row][col] = count;
        count ++;

        if (count == board.length * board.length) {
            display(board);
            return true;
        }
        // up left
        if(Moves(board, row-2, col-1, placed,count)) return true;
        // up right
        if(Moves(board, row-2, col+1, placed, count))
            return true;
        // down left
        if(Moves(board, row+2, col-1, placed, count))
            return true;
        // down right
        if(Moves(board, row+2, col+1, placed, count))return true;
        //left up
        if(Moves(board, row - 1, col -2, placed, count))
            return true;
        // right up 
        if(Moves(board, row - 1, col + 2, placed, count))
            return true;
        // left down 
        if(Moves(board, row + 1, col - 2, placed, count))
            return true;
        // right down 
        if(Moves(board, row + 1, col + 2, placed, count))
            return true;

        placed[row][col] = false;
        board[row][col] = -1;

        return false;

    }

    public static void main(String[] args) {
        int n = 5;
        int board[][]= new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = -1;
            }
        }
        boolean placed[][] = new boolean[n][n];
        Moves(board, 0, 0,placed,0);
    }
}
