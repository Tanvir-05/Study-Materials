
class Student {

    String name;
    int age;

    public Student(String name, int age) {      // Constructor crate
        this.name = name;
        this.age = age;
    }

    public void PrintInfo() {
        System.out.println("Name : " + this.name);
        System.out.println("age : " + this.age);
    }
}

// Here Student(yellow) is the constructor 
// Constructor has three types  non parameter,parameter,Copy
// Constructor name and class name should be same
// constructor is a function
// Constructor returns nothing, one object = one constructor
public class Constructor {

    public static void main(String[] args) {
        Student stu = new Student("tanvir", 22); //parameter Constructor
        stu.PrintInfo();
    }
}
