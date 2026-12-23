package Recursion_2.Practice;

// For a given integer array of size N. You have to find all the occurrences
// (indices)of a given element(Key)and print them.Use a recursive function to solve this problem.Sample Input:arr[]={3,2,4,5,6,2,7,2,2},key=2 Sample Output:1 5 7 8

public class Q1 {
    public static void index(int [] arr , int key){
        int i =0;
        int count=0;
        index(arr,key,i,count);
    }
    public static void index(int[] arr,int key,int i,int count){
        if(i==arr.length){
            if(count ==0)
                System.out.println("No such key in the array");
            return ;
        }
        if (arr[i]==key){
            System.out.print(i+" ");
            count++;
        }
        index(arr, key, i+1, count);
    }

    public static void main(String[] args) {
        int arr[]={3,2,4,5,6,2,7,2,2};
        int key=2;
        index(arr, key);
    }
}
