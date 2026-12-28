package Recursion_2.Practice;

public class StringPalindrome {
    public static boolean palindrom(String str){
        int i = 0;
        int j = str.length()-1;
        return palindrom(str,i,j);
        }
    public static boolean palindrom(String str , int i , int j){
        if(i>=j) return true;
        if(str.charAt(i)==str.charAt(j)){
            return palindrom(str, i + 1, j - 1);
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        System.out.println(palindrom("abba"));
    }
}
