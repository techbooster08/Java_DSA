public class StaticAndSuper{
    public static void main(String[] args) {
        
    }
}

class Student{
    String name;
    int roll;
    // static variabele is created only one time for every object of class
    static String school;

    void setName(String name){
        this.name = name;
    }

    String getName(){
        return this.name;
    }

}


class Animal{
    String color;
    Animal(){
        System.out.println("Animal constructor called");
    }
}

class Horese extends  Animal{

    Horese() {
        // super keyword is used to access parent class properties
        super();
        super.color = "blue";
    }
    
}

