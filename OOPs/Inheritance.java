package OOPs;

public class Inheritance {
    public static void main(String[] args) {
        fish f1 = new fish();
        System.out.println("Single level");
        // Single level
        f1.eat(); 
    //  Due to inheritance we can use eat fxn of base clas

        System.out.println("\nMulti-level");
        Dogs d1 = new Dogs();
        // Multi-level
        d1.eat(); 
        int leg= d1.leg=4;
        System.out.println(leg+"\n");

        System.out.println("Hierarchial inheritance");
        birds b1 = new birds();
        // Hierarchial inheritance
        b1.fly();
        b1.eat();
        f1.swim();
        f1.breath();
        System.out.println();

        // Hybride inheritance : it is nothing but combination of 2 or more inheritances
        System.out.println("Hybrid Inheritance");
        cat c1 = new cat();
        c1.sound();
    }
}

// Base class
class animal{
    String color;
    void eat(){
        System.out.println("Eat");
    }
    void breath(){
        System.out.println("Breaths");
    }
}

// Derived Class or Sub Class

// Single level inheritance

// extends keyword used to inherite properties
class fish extends animal{ 
    int fins;
    void swim(){
        System.out.println("Swim");
    }
}

// Multilevel Inheritance

// Animal -> Mammals ->Dog
class Mammal extends animal{
    int leg;
}

class Dogs extends Mammal{
    String Bread;
}

// Hierarchial inheritance
// Animal -> fish
// Animal ->Bird
class birds extends animal {
    void fly(){
        System.out.println("fly");
    }
}

// Hybrid Inheritace

// Animal -> Mammals ->Dog
// Animal -> Mammals ->Cat
// Animal -> fish
// Animal ->Bird
class cat extends Mammal{
    void sound(){
        System.out.println("Meoww...");
    }
}
