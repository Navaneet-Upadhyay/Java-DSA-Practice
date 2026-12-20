package OOPs;
public class Constructor{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Navaneet");
        Student s3 = new Student(560);
        System.out.println(s1.Name+" "+s1.RollNo);
        System.out.println(s2.Name);
        System.out.println(s3.RollNo);
    }

}

class Student {
    String Name;
    int RollNo;

    // Constructor (Same name as class)
    // Non Parameterised Constructor
    Student() {
        System.out.println("Constructor is called...!");
    }
    
    // Parameterised Constructor
    Student(String name){
        this.Name = name;
    }
    Student(int roll){
        this.RollNo = roll;
    }
}