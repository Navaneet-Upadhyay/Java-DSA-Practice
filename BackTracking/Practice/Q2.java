package BackTracking.Practice;

/*
Keypad Combinations
Given a string containing digits from 2-9 inclusive, print all possible letter combinations that
the number could represent. You can print the answer in any order.
A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1
does not map to any letters.
Sample Input 1 : digits = "23"
Sample Output 1 : "ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"
*/
public class Q2 {
    public static char[][] alp = {{},{},{'a','b','c'},{'d','e','f'},{'g','h','i'},{'j','k','l'},{'m','n','o'},{'p','q','r','s'},{'t','u','v'},{'w','x','y','z'}};

    public static void map(String digits, int i,String ns){
       
        if(i==digits.length()){
            System.out.println(ns);
            return ;
        }
        
        int digit = digits.charAt(i)-'0';
        if (digit< 2 || digit >9) {
            System.out.println("empty");
            return;
        }
        for (int idx = 0; idx<alp[digit].length;idx++){
            map(digits,i+1, ns+alp[digit][idx]);
        }
    }

    public static void main(String[] args) {
        map("23", 0, "");
    }
}
