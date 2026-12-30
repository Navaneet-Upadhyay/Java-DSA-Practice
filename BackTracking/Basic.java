package BackTracking;
public class Basic {
    public static void change(int arr[], int i){
        if(i==arr.length){
            display(arr);
            System.out.println();
            return ;
        }
        arr[i] = i+1;
        change(arr, i+1);
        arr[i]=arr[i]-2;
    }
    public static void display(int arr[]){
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = new int[5];
        change(arr, 0);
        display(arr);
    }
}