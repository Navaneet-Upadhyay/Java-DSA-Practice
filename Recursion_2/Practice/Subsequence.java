package Recursion_2.Practice;

public class Subsequence {
    public static void sequence(String str,int i,String ans){
        if(i==str.length()){
            System.out.println(ans);
            return ;
        }
        // Include current character
        sequence(str, i + 1, ans + str.charAt(i));

        // Exclude current character
        sequence(str, i + 1, ans);
    }
    public static void main(String[] args) {
        sequence("abc", 0,"");
    }
}
