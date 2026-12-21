package Recursion;

public class nTo1 {
    public static void decrease(int n){
        System.out.print(n+" ");
        if (n==1) return ;
        decrease(n-1);
        
    }
    public static void main(String[] args) {
        decrease(10);
    }
}
