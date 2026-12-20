package OOPs.Abstraction;

public class Interfaces {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.move();
    }
}

interface ChessPlayer{
    void move();
}

class Queen implements ChessPlayer{
    public void move(){
        System.out.println("Up, Down, Left, Right, Diagonal (in all directions)");
    }
}
class Rook implements ChessPlayer{
    public void move() {
        System.out.println("Up, Down, Left, Right");
    }
}

class King implements ChessPlayer{
    public void move() {
        System.out.println("Up, Down, Left, Right, Diagonal-(in all directions only one step )");
    }
}
