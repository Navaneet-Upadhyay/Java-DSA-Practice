package Recursion_2;

public class Friends_Pairing {
    public static int friends(int n){
        if(n==1||n==0) return 1;
        // Choice

        //  Stay Single
        int single = friends(n-1);

        // Make pair
        int pair =(n-1) * friends(n-2);

        // Total ways
        return single+pair;
    }
    public static void main(String[] args) {
        System.out.println(friends(5));
    }
}
