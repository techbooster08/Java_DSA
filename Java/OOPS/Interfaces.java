public  class Interfaces{
    public static void main(String[] args) {
        Bear b = new Bear();
        b.foodSource();
    }
}

// interface act as blueprint for class
interface  ChessPlayer{
    void moves(); // interfaces can have only abstract methods
}

interface Herbivore{
    void foodSource();
}

interface Carnivore{
    void foodSource();
}

//multiple inheritance using interfaces
class Bear implements Herbivore, Carnivore{
    public void  foodSource(){
        System.out.println("can eat both plants and animal based food");
    }
}






class Queen implements  ChessPlayer{
    
    public void moves(){
        System.out.println("up, down, left, right, diagonal in all 4 directions");
    }
}

class Rook implements  ChessPlayer{

    public void moves(){
        System.out.println("up, down, left, right");
    }
}