package Divide_Conquer;

public class QuickSort {
    public static void Print(int[] arr) {
        System.out.print("Array is : [ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i != arr.length - 1) {
                System.out.print(" , ");
            }
        }
        System.out.print(" ]");
    }

    public static void Sort(int[] arr) {
        int si = 0;
        int ei = arr.length - 1;
        Sort(arr, si, ei);
    }

    public static void Sort(int[] arr, int si, int ei) {
        if (si >= ei)
            return;
        // pivote index
        int pidx= Pivot(arr, si, ei);
        // Left branch
        Sort(arr, si, pidx-1);
        // Right branch
        Sort(arr, pidx+1, ei);
    }
    public static int Pivot(int[] arr, int si, int ei){
        int pivot=arr[ei];
        int i = si-1;
        for(int j = si;j<ei;j++){
            if(arr[j]<pivot){
                int temp = arr[j];
                arr[j] = arr[++i];
                arr[i] = temp;
            }
        }
        int temp = arr[++i];
        arr[i] = pivot;
        arr[ei] = temp;

        return i;
    }
    public static void main(String[] args) {
        int[] arr = { 2, 8, 3, 5, 4, 6,-5 };
        Sort(arr);
        Print(arr);
    }
}
