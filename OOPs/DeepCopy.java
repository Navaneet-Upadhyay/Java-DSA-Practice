package OOPs;

public class DeepCopy{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Navaneet";
        s1.roll = 560; 
        s1.password = "Navaneet 789";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        // Copy
        Student s2 = new Student(s1); 
        s2.password = "NAVAN";
        s1.roll = 13;
        System.out.println(s2.roll); // 560
        s1.marks[2] = 100;
       
        // No change due to deep copy
        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);// 100 90 80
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
    // deep copy constructor
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for( int i=0; i<marks.length;i++){
            this.marks[i]=s1.marks[i];
        }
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

// Java does not have destructors like C++.
// The Garbage Collector automatically reclaims memory occupied by objects that are no longer reachable.