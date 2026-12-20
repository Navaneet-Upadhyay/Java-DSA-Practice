package OOPs;

public class Copy_Constructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Navaneet";
        s1.roll = 560; // int → value gets copied.
        s1.password="Navaneet 789";
        s1.marks[0]=100;
        s1.marks[1] = 90;
        s1.marks[2] =80;
        Student s2 = new Student(s1); //Copy
        s2.password="NAVAN";
        s1.roll=13; 
        System.out.println(s2.roll); //560
        s1.marks[2]=100; 
        // marks[] → reference gets copied (when assigned directly).
        for ( int i=0;i<3;i++){
            System.out.println(s2.marks[i]);// 100 90 100
        }
    }
}

class Student {
    String name;
    int roll;
    String password;
    int[] marks;

    // Copy Constructor (ususally copies all properties but can be modified as per
    // need)
    // shallow copy constructor
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.marks = s1.marks;
    }

    Student() {
        marks = new int[3];
        System.out.println("Constructor is called...!");
    }

    Student(String name) {
        this.name = name;
        marks = new int[3];
    }

    Student(int roll) {
        this.roll = roll;
        marks = new int[3];
    }
}