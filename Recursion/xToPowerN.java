package Recursion;

public class xToPowerN {
    public static long value(int x,int n){
        if(n==0) return 1;
        return x*value(x, n-1);
    }

    // Optimised Method
    public static long optimised(int x , int n){
        if(n==1) return x;
        // Logic for half power
        // if(n%2 == 0){
        //     return (optimised(x, n/2) * optimised(x, n/2));
        // }else{
        //     return (x * optimised(x, n/2) * optimised(x, n/2));
        // }
        long half = optimised(x, n/2);
        if(n%2 == 0){
            return (half * half);
        }else{
            return (x * half* half);
        }
    }
    public static void main(String[] args) {
        System.out.println(value(2, 5));
        System.out.println(optimised(2, 5));
    }
}
