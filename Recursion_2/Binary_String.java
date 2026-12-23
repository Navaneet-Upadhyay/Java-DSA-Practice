package Recursion_2;
// No Consecutive 1 for binary string
public class Binary_String {
    public static void str(int n){
        int last_place = 0;
        String st="";
        str (n,last_place,st);
    }
    public static void str(int n , int lp,String st){
        if (n==0){
            System.out.println(st);
            return ;
        }
        if (lp==0){
            str(n-1, 0, st+"0");
            str(n-1,1,st+"1");
        }else{
            str(n - 1, 0, st+"0");
        }
    }
    public static void main(String[] args) {
        str(3);
    }
}
