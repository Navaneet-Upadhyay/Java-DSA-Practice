package Recursion_2.Practice;

// You are given a number (eg - 2019), convert it into a String of english like
// “two zero one nine”. Use a recursive function to solve this problem.
// NOTE - The digits of the number will only be in the range 0-9 and the last digit of a number
// can’t be 0.
// Sample Input : 1947
// Sample Output : “one nine four seven”

public class Q2 {
    public static void numToStr (int n){
        String arr[] = {"Zero","One","Two","Three","Four","Five","Six","Seven","Eight","Nine"};
        numToStr(n, arr);
    }
     public static void numToStr(int n,String[] arr){
        int i=n%10;
        if (n == 0 )
            return;
        numToStr(n/10,arr);
        System.out.print(arr[i]+" ");
    }
    public static void main(String[] args) {
        int n=1036;
        if(n%10 !=0){
            numToStr(n);
        }
    }
}
