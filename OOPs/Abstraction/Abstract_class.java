package OOPs.Abstraction;

public class Abstract_class {
    public static void main(String[] args) {
        Horse h1 = new Horse();
        h1.eat();
        h1.walk();
        System.out.println(h1.color);
        h1.changeColor("Black");
        System.out.println(h1.color);
        Chicken c1 = new Chicken();
        c1.eat();
        c1.walk();
        System.out.println(c1.color);

        // Constructor Hierarchy
        System.out.println("\nConstructor Hierarchy");
        // Animal -> Horse -> Mustang
        Mustang m = new Mustang();
        m.changeColor("Red");;
        System.out.println(m.color);

        
    }
}
// abstract keyword for Abstract class
// can't create instance of abstract class
abstract class Animal{
    String color;
    Animal(){
        System.out.println("Animal constructor called");
        color = "brown"; //defaut value for color
    }
    void eat(){
        System.out.println("Animal eats.");
    }
    // abstract keyword for abstract method
    // all subclasses must have following  abstract method
    abstract void walk();
}
class Horse extends Animal{
    Horse(){
        System.out.println("Horse constructor called");
    }
    void changeColor(String newColor){
        color = newColor;
    }
    void walk(){
        System.out.println("Walks on 4 legs.");
    }
}
class Chicken extends Animal{
    void changeColor(String newColor) {
        color = newColor;
    }
    void walk(){
        System.out.println("Walks on 2 legs.");
    }
}

class Mustang extends Horse{
    Mustang(){
        System.out.println("Mustang constructor called");
    }
}

