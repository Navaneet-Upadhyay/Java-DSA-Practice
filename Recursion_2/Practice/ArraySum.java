package Recursion_2.Practice;

public class ArraySum {
    public static int sum( int[] arr ){
        int i = 0;
        return sum(arr, i);
    }
    public static int sum( int [] arr ,int i){
        if( i==arr.length) 
            return 0;
        return arr[i]+ sum(arr, i+1);
    }
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8};
        System.out.println(sum(arr));
    }
    
}