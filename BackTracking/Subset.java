package BackTracking;

public class Subset {
    public static void set(String str , int i, String ns){
        if(i == str.length()){
            if(ns.length()==0){
                System.out.print("null ");
            }else{
            System.out.print(ns + " ");
            }
            return ;
        }
        set(str, i+1, ns+str.charAt(i));
        set(str, i+1, ns);
    }
    public static void main(String[] args) {
        set("abc", 0, "");
    }
}
