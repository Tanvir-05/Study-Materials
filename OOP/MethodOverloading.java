
class Student {

    String name;
    int age;

    public void StudentInfo(String name) {
        System.out.println("name : " + name);
    }

    public void StudentInfo(int age) {
        System.out.println("age : " + age);
    }

    public void StudentInfo(String name, int age) {
        System.out.println(name + " " + age);
    }

}

public class MethodOverloading {

    public static void main(String[] args) {

        Student std1 = new Student();
        std1.name = "tanvir";
        std1.age = 23;
        std1.StudentInfo(std1.name);    // use 
        std1.StudentInfo(std1.age);
        std1.StudentInfo(std1.name, std1.age);

    }
}
