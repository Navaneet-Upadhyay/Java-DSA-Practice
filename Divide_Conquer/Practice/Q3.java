package Divide_Conquer.Practice;
// Modified MergeSot
/*Inversion Count: For an array, inversion count indicates how far (or close) the array is from
being sorted. If the array is already sorted then the inversion count is 0. If an array is
sorted in the reverse order then the inversion count is the maximum.
Formally, two elements a[i] and a[j] form an inversion if a[i] > a[j] and i < j.
Sample Input 1 : N = 5, arr[ ] = {2, 4, 1, 3, 5}
Sample Output 1 : 3, because it has 3 inversions - (2, 1), (4, 1), (4, 3). */
public class Q3 {

    public static int countInversions(int[] arr, int si, int ei) {

        // Base case
        if (si >= ei) return 0;

        int mid = si + (ei - si) / 2;

        // Divide and count inversions in both halves
        int leftCount = countInversions(arr, si, mid);
        int rightCount = countInversions(arr, mid + 1, ei);

        // Count inversions while merging
        int mergeCount = merge(arr, si, mid, ei);

        return leftCount + rightCount + mergeCount;
    }

    public static int merge(int[] arr, int si, int mid, int ei) {

        int[] temp = new int[ei - si + 1];

        int i = si;
        int j = mid + 1;
        int k = 0;
        int count = 0;

        while (i <= mid && j <= ei) {

            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } 
            else {
                temp[k++] = arr[j++];

                // All remaining left elements form inversions
                count += (mid - i + 1);
            }
        }

        // Copy remaining left elements
        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        // Copy remaining right elements
        while (j <= ei) {
            temp[k++] = arr[j++];
        }

        // Copy sorted elements back
        for (i = si, k = 0; i <= ei; i++, k++) {
            arr[i] = temp[k];
        }

        return count;
    }

    public static void main(String[] args) {

        int[] arr = {2, 4, 1, 3, 5};

        int count = countInversions(arr, 0, arr.length - 1);

        System.out.println("Inversion Count: " + count);
    }
}
