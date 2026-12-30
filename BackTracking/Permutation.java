package BackTracking;

public class Permutation {
    public static void choice(String str, String ns){
        if(str.isEmpty()) {
            System.out.print(ns+" ");
            return ;
        }

        for (int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            String newstr = str.substring(0, i)+str.substring(i+1);
            choice(newstr, ns+ch);
        }
    }
    public static void main(String[] args) {
        choice("abc", "");
    }
}
