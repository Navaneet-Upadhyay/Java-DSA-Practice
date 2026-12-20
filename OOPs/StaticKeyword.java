package OOPs;

public class StaticKeyword {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.SchoolName = "RGIT"; // Same for all as static
        Student s2 = new Student();
        s2.setName("Navaneet");
        
        System.out.println(s2.getName()+" "+s2.SchoolName);

        Branch b1 = new Branch();
        System.out.println(b1.code);
    }
}

class Student{
    String name;
    int roll;
    int code;
    // Static variable gets memory only once
    static String SchoolName;

    void setName(String name){
        this.name = name;
    }
    String getName() {
        return this.name;
    }
}

class Branch extends Student{
    Branch(){
        // supper reffers immediate parent class
        super.code = 46531;
    }
}