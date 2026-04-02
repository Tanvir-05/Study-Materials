class Employee {
    // Fields (better to keep them private for encapsulation)
    private String name;
    private int id;
    private double salary;
    private String team;

    // Method to set employee information
    public void empInfo(String name, int id, double salary, String team) {
        this.name = name;
        this.id = id;
        this.salary = salary;
        this.team = team;
    }

    // Method to display info
    public void showInfo() {
        System.out.println("Name: " + name + ", ID: " + id + ", Salary: " + salary + ", Team: " + team);
    }
}

// Admin extends Employee (Inheritance)
class Admin extends Employee {
    private String designation;

    // Parameterized Constructor
    public Admin(String designation) {
        this.designation = designation;
    }

    // Default Constructor
    @Override
    public void showInfo() {
        super.showInfo(); // call parent method
        System.out.println("Designation: " + designation);
    }

    public static void main(String[] args) {
        // Creating two objects as requested
        Admin admin1 = new Admin("System Manager");
        admin1.empInfo("Alice", 101, 55000, "IT");

        Admin admin2 = new Admin("HR Lead");
        admin2.empInfo("Bob", 102, 60000, "HR");

        // Displaying outputs
        admin1.showInfo();
        admin2.showInfo();
    }
}