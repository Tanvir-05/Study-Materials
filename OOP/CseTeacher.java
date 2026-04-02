
class Teacher { //Parent Class

    String designation;
    String uniName;

    public void job() {
        System.out.println("Welcome to DIU");
    }
}

public class CseTeacher extends Teacher {    //inheritence //Chlid Class
//Is - a relationship 
// cse teacher is a teacher

    String name;

    public static void main(String[] args) {
        CseTeacher obj = new CseTeacher();
        obj.designation = "Lecturer";
        obj.uniName = "DIU";
        obj.name = "Tanvir";

        System.out.println("Name: " + obj.name);
        System.out.println("University Name: " + obj.uniName);
        System.out.println("Designation: " + obj.designation);
        obj.job();
    }

}
