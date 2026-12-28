package Recursion_2.Practice;

public class ArrayMax {
    public static int max(int[] arr){
        int i = 0;
        int max = arr[0];
        return max(arr, i, max);
    }
    public static  int max(int[] arr,int i,int max){
        if(i==arr.length-1) return max;
        if(arr[i+1]>max){
            max = arr[i+1];
        }
        return max(arr, i+1, max);
    }
    public static void main(String[] args) {
        int arr [] = { 3, 8, 2, 9, 5};
        System.out.println(max(arr));
    }
}
