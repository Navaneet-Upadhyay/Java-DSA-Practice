package Recursion_2;

public class Duplicates {
    public static  String remove(String str){
        StringBuilder sb = new StringBuilder();
        int i = 0;
        return remove(str , sb , i);
    }
    public static String remove(String str, StringBuilder sb, int i){
        if(i==str.length()) return sb.toString();
        char ch = str.charAt(i);
        if(sb.indexOf(String.valueOf(ch))==-1){
            sb.append(ch);
        }
        return remove(str,sb,i+1);
    }
    public static void main (String arg[]){
        System.out.println(remove("navaneet upadhyay"));
    }
}
