class Student {
    String name ;
    int age ;

    public Student(Student std2) { 
        this.name = std2.name;
        this.age = std2.age;
    }

    public void PrintInfo () {
        System.out.println("Name : "+this.name);
        System.out.println("Age :"+this.age);
    }

    public Student() {

    }
}

public class CopyConstructor {
    public static void main(String[] args) {
        Student std1 = new Student();
        std1.name = "tanvir";
        std1.age = 23;

        Student std2 = new Student(std1);

        std2.PrintInfo();

    }
}