public class Abstraction{

    public static void main(String[] args) {
        Horse horse = new Horse();
        horse.walk();
        Hen hen = new Hen();
        hen.walk();

    }
}

// we cannot directly create object of absttract class  in can have derived class which can have object
 abstract class Animal{
    String color;
    Animal(){
        color = "brown";
        System.out.println(color);
    }

    // abstract function need to redefined  in child class 
    abstract void walk();
 }

 class Horse extends  Animal{
    //whenever we create a child class object parent class constructor is called first later child class constructor is called.
    void chahgeColor(){
        color = "dark brown";
    }

    void walk(){ // this abstraction function definded
        System.out.println("can walk on 4 legs");
    }
 }

 class Hen extends Animal{
    void chahgeColor(){
        color = "White";
    }

    void walk(){
         System.out.println("can walk on 2 legs");
    }
 }