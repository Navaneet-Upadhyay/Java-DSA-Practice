package OOPs.Practice;

public class Interfaces {
    public static void main(String[] args) {
        Beer b = new Beer();
        b.eats();
        b.danger();
        b.live();
    }

}

interface Herbivore {
    void eats();
    void danger();
}

interface Carnivore {
    void eats();
    void live();
}

class Beer implements Carnivore, Herbivore {
    public void eats() {
        System.out.println("Flesh and Grasses");
    }

    public void live() {
        System.out.println("Lives in jungle");
    }

    public void danger() {
        System.out.println("Much dangerous");
    }
}