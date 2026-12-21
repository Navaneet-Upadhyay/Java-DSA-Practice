package Recursion;

public class print1Ton {
    public static void increase(int num){
        if (num == 0)
            return;
        increase(num-1);
        System.out.print(num+" ");
    }
    public static void main(String[] args) {
        increase(10);
    }
}
