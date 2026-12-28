package Divide_Conquer;

// Rotated Sorted or Modified Binary search
public class SortedRotated {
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

    public static int Sort(int[] arr,int target) {
    int si = 0;
    int ei = arr.length - 1;
    return Sort(arr, target,si, ei);
    }

    public static int Sort(int[] arr, int target, int si, int ei) {
        if (si > ei)
            return -1;

        int mid = si + (ei - si) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        // Line 1: Left half is sorted
        if (arr[si] <= arr[mid]) {

            if (arr[si] <= target && target <= arr[mid]) {
                return Sort(arr, target, si, mid - 1);
            } else {
                return Sort(arr, target, mid + 1, ei);
            }

        } else { // Line 2: Right half is sorted

            if (arr[mid] <= target && target <= arr[ei]) {
                return Sort(arr, target, mid + 1, ei);
            } else {
                return Sort(arr, target, si, mid - 1);
            }
        }
    }
    // public static int Sort(int[] arr, int target) {
    //     int si = 0;
    //     int ei = arr.length - 1;
    //     while (si <= ei) {
    //         int mid = (si + ei) / 2;
    //         if (arr[mid] == target)
    //             return mid;
    //         if (arr[si] < arr[mid]) { // Line 1
    //             if (arr[si] <= target && target <= arr[mid]) {
    //                 ei = mid - 1;
    //             } else {
    //                 si = mid + 1;
    //             }
    //         } else {
    //             if (arr[mid] <= target && target <= arr[ei]) {
    //                 si = mid + 1;
    //             } else {
    //                 ei = mid - 1;
    //             }
    //         }
    //     }
    //     return -1;
    // }

    public static void main(String[] args) {
        int[] arr = { 4, 5, 6, 7, 0, 1, 2, 3 };
        System.out.println(Sort(arr, 2));
    }
}
