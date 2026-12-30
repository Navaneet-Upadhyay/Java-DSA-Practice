package BackTracking;

public class GridWays {
    public static int Ways(int row,int col,int tx,int ty){
        if(row==tx-1&& col == ty-1){ // last cell condition
            return 1;
        }else if(row==tx || col == ty ){ // boundary cross condition
            return 0;
        }
        int down = Ways(row+1, col, tx, ty);
        int right = Ways(row, col+1, tx, ty);
        return down + right;
    }
    public static void main(String[] args) {
          System.out.println(Ways(0, 0, 3, 4));
    }
}
