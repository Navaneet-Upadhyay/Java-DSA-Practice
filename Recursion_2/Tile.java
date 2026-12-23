package Recursion_2;
// Que find the number of ways a( 2 X 1 )tile fills space of (2 X n)
public class Tile {
    public static int ways(int n){
        if (n == 0 || n == 1)
            return 1;
        // Kaam
        // Vertical
        int ver=ways(n-1);
        // Horizontal
        int hor = ways(n-2);
        return (ver+hor);
    }
    public static void main(String[] args) {
        System.out.println(ways(5));
    }
}
