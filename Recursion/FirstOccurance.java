package Recursion;

public class FirstOccurance {
    // Method overriding
    public static int index(int [] arr,int key){
        return index(arr,key,0);
    }
    public static int index(int arr[],int key, int i){
        if(i==(arr.length)) return -1;
        if(key == arr[i]) return i;
        return index(arr, key,i+1);
    }
    public static void main(String[] args) {
        int arr[] = { 1, 3, 5, 62, 6, 8, 10,62 };
        System.out.println(index(arr, 62));
    }
}
