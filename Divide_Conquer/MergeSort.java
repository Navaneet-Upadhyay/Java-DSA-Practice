package Divide_Conquer;

public class MergeSort {
    public static void Print(int [] arr){
        System.out.print("Array is : [ ");
        for (int i = 0 ; i < arr.length;i++){
            System.out.print(arr[i]);
            if(i!=arr.length-1){
                System.out.print(" , ");
            }
        }
        System.out.print(" ]");
    }
    public static void Sort(int[] arr){
        int si = 0;
        int ei = arr.length-1;
        Sort(arr,si,ei);
    }
    public static void Sort(int[] arr,int si , int ei){
        if(si>=ei) return ;
        int mid = si + (ei-si)/2;
        // Left branch
        Sort(arr , si,mid);
        // Right branch
        Sort(arr, mid+1, ei);
        // merge
        Merge(arr, si, mid, ei);
    }

    public static void Merge(int arr[],int si,int mid , int ei){
        int temp[] = new int[ei-si+1];
        int i = si;
        int j= mid+1;
        int k = 0;
        while(i<=mid && j<=ei){
            if(arr[i]<=arr[j]){
                temp[k]=arr[i];
                i++;

            }else{
                temp[k]= arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            temp[k++]= arr[i++];
        }
        while (j <= ei) {
            temp[k++] = arr[j++];
        }
        for (i=si, k=0; k<temp.length;i++,k++){
            arr[i]=temp[k];
        }
    }
   public static void main(String[] args) {
        int [] arr = {2,8,3,5,4,6};
        Sort(arr);
        Print(arr);
   } 
}
