class Pen { // blueprint of Pen
String color;  //local variable
String type;

public void write() {
    System.out.println("Writing Something"); // method in class
}
}


public  class OOP {
    public static void main(String[] args) {
        Pen pen1 = new Pen();
        pen1.color = "red";
        pen1.type = "gel";
        pen1.write();
    }
}
