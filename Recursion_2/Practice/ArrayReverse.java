package Recursion_2.Practice;

public class ArrayReverse {
    public static void reverse(int[] arr){
        int i=0;
        reverse(arr,i);
    }
    public static void reverse(int[] arr, int i){
        if(i==arr.length) return ;
        reverse(arr,i+1);
        System.out.print(arr[i]+" ");
    }
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        reverse(arr);
    }
}
