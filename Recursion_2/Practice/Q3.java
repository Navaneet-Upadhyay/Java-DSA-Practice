package Recursion_2.Practice;

// Question 3 : Write a program to find Length of a String using Recursion.

public class Q3 {
    public static void strLen(String str){
        int i =0;
        strLen(str, i);
    }
    public static void strLen(String str, int i){
        if(str.isEmpty()){
            System.out.println(i);
            return ;
        }
        str=str.substring(1);
        strLen(str, i+1);
    }
    public static void main(String[] args) {
        strLen("Navaneet");
    }
}
