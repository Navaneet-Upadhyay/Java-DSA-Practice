package Divide_Conquer.Practice;

/*
Question 1 : Apply Merge sort to sort an array of Strings. (Assume that all the characters in
all the Strings are in lowercase). (EASY)
Sample Input 1 : arr = { "sun", "earth", "mars", "mercury" }
Sample Output 1 : arr = { "earth", "mars", "mercury", "sun"}
 */
public class Q1 {
    public static void display(String[] str){
        for (int i = 0;i<str.length;i++){
            System.out.print(str[i]+" ");
        }
    }
    public static void StrSort( String[] str, int si, int ei){
        if(si>=ei) return ;
        int mid = (si+ei)/2;
        StrSort(str, si, mid);
        StrSort(str, mid+1, ei);
        Merge(str, si, ei, mid);
    }
    public static void Merge(String[] str, int si, int ei,int mid){
        int i = si;
        int k = 0;
        int j=mid+1;
        String temp[] = new String[ei-si+1];
        while(i<=mid && j<= ei){
            if((str[i].compareTo(str[j]))>0){
                temp[k]=str[j];
                j++;
            }else{
                temp[k]=str[i];
                i++;
            }
            k++;
        }
        while (i <= mid) {
            temp[k++] = str[i++];
        }
        while (j <= ei) {
            temp[k++] = str[j++];
        }
        for (i=si,k=0;k<temp.length;i++,k++){
            str[i]=temp[k];
        }

    }
    public static void main(String[] args) {
        String str[]={"sun", "earth", "mars", "mercury"};
        StrSort(str, 0, str.length-1);
        display(str);
    }
   
}
