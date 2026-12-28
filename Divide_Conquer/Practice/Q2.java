package Divide_Conquer.Practice;

/*Question 2 : Given an array arr of size n, return the majority element. (MEDIUM)
The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume
that the majority element always exists in the array.
Sample Input 1 : arr = [3,2,3]
Sample Output 1 : 3
Sample Input 2 : arr = [2,2,1,1,1,2,2]
Sample Output 2 : 2 */
public class Q2 {
    public static int majority(int[] arr, int si, int ei) {
        if (si == ei)
            return arr[si];
        int mid = (si + ei) / 2;

        int left = majority(arr, si, mid);
        int right = majority(arr, mid + 1, ei);

        if (left == right) {
            return left;
        } else {
            int leftcount = 0;
            int rightcount = 0;
            for (int i = si; i <= ei; i++) {
                if (arr[i] == left)
                    leftcount++;
                if (arr[i] == right)
                    rightcount++;
            }
            int major = (ei - si + 1) / 2;
            if (leftcount > major){
                return left;
            }
            if (rightcount > major){
                return right;
            }
            return -1;

        }

    }

    public static void main(String arg[]) {
        int arr[] = { 2, 2, 1, 1, 1, 2, 2 };
        System.out.println(majority(arr, 0, arr.length-1));
    }
}
