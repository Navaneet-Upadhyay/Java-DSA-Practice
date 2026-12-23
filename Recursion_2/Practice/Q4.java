package Recursion_2.Practice;

/*
Question 4 : We are given a string S, we need to find the count of all contiguous substrings
starting and ending with the same character.
Sample Input 1 : S = "abcab"
Sample Output 1 : 7
There are 15 substrings of "abcab" : a, ab, abc, abca, abcab, b, bc, bca, bcab, c, ca, cab, a, ab, b
Out of the above substrings, there are 7 substrings : a, abca, b, bcab, c, a and b. So, only 7
contiguous substrings start and end with the same character.
 */
public class Q4 {
    public static int count(String str){
        int i=0;
        int j = 0;
        return count(str, i, j);
    }
    public static int count(String str, int i, int j) {
        if (i == str.length())
            return 0;

        if (j == str.length()) {
            return count(str, i + 1, i + 1);
        }

        int ans = 0;

        if (str.charAt(i) == str.charAt(j)) {
            ans = 1;
        }

        return ans + count(str, i, j + 1);
    }

    public static void main(String[] args) {
        System.out.println(count("aba"));
    }
}
