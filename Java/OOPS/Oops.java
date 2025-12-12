
@SuppressWarnings("unused")
public class Oops{
    public static void main(String args[]){
        // constructor overloading
        // Student s1 = new Student(); 
        // Student s2 = new Student("Akash");
        // Student s3 = new Student(8);


        Student s1 = new Student();
        s1.name = "Akash";
        s1.roll = 8;
        Student s2 = new Student(s1); //copy

        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        for (int i = 0; i < s2.marks.length; i++) {
            System.out.println(s2.marks[i]);
        }
    }
}

@SuppressWarnings("unused")
class Student{
    String name;
    int roll;
    int marks[];
    // Normal constructor
    Student() {
        marks = new int[3];
        System.out.println("Constructor called");
    }
    
    // Parametarized constructor
    // Student(String name){
    //     this.name = name;
    // }

    // Student(int roll){
    //     this.roll = roll;
    // }

    //Shallow copy constructor
    Student(Student s1) {
    marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        this.marks = s1.marks;
        // changes on s1 will directly reflect on this created object
    }

    // Deep copy constructor
    // Student(Student s1){
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;

    //     for(int i = 0; i < marks.length; i++){
    //         this.marks[i] = s1.marks[i]; 
    //     }
    // // changes on s1 will not reflect this object
    // }
    
}