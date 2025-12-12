public class Inheritance{
    public static void main(String[] args) {
        Animal new1 = new Animal();
        new1.eat();
        new1.breathe();
    }
}

// base class
 @SuppressWarnings("unused")
class Animal{
   
    String Color;
    
    void eat(){
        System.out.println("eats");
    }

    void breathe(){
        System.out.println("breaths");
    }
}

// Derived class
 @SuppressWarnings("unused")
class Fish extends Animal{
    int fins;

    void swim(){
        System.out.println("Swims in water");
    }
}

// single level inheritance
 @SuppressWarnings("unused")
class Mammal extends  Animal{
    int leg;
}

// Multiple level inheritance
 @SuppressWarnings("unused")
class dog extends  Mammal{
    String breed;
}

// hirerchical inheritance means multiple classes derived from 1 class
// hybrid inheritance means level of multiple level inheritance increases creating a tree like structure