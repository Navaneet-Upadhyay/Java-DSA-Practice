package Recursion_2.Practice;

// TOWER OF HANOI

public class TowerOfHanoi {
    public static void tower(int n){
        tower(n, "Source", "Helper", "Destination");
    }
    public static void tower(int n,String S, String H , String D){
        if(n==1){
            System.out.println("transfer disk " + n + " from " + S + " to " + D);
            return ;
        }
        tower(n-1,S, D,H);
        System.out.println("transfer disk "+n+" from "+S+" to "+D);
        tower(n-1, H, S, D);
    }
    public static void main(String[] args) {
        int n=3;
        tower(n);
    }
}
