package OOPs;

public class Polymorphism {
    public static void main(String[] args) {
        
        // Function Overloading
        calculate cal = new calculate();
        System.out.println(cal.sum(13, 16));
        System.out.println(cal.sum((float)13.60, (float)46.56));
        System.out.println(cal.sum(13, 23, 46));

        // Function Overriding
        Animal a;
        a = new Deer();
        a.eat();
        a=new Lion();
        a.eat();
    }
    
}
class calculate{

    // Function Overloading(Compile Time Polymorphism)

    int sum(int a,int b){
    return (a+b);
    }

    // Same fxn name, same parameters different data type
    float sum(float a, float b){
        return (a+b);
    }

    // Same fxn name, same data type different numbers of   parameters
    int sum(int a , int b, int c){
        return (a+b+c);
    }
}

// Fuction overriding (Run time Polymorphism)
class Animal{
    void eat(){
        System.out.println("Animal eats");
    }
}
class Deer extends Animal{
    void eat(){
        System.out.println("Eats Grass!!");
    }
}
class Lion extends Animal{
        void eat(){
        System.out.println("Eats flesh");
    }
}