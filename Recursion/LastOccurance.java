package Recursion;

public class LastOccurance {
    public static int lastoccure(int arr[],int key , int i){
        if(i==-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return lastoccure(arr, key, (i-1));
    }
    public static int lastoccure(int arr[],int key){
        return lastoccure(arr, key,arr.length-1);
    }
    public static void main(String[] args) {
        int arr []={1,6,8,3,4,5,6,1,3,5,8};
        System.out.println(lastoccure(arr, 3));
    }
}
