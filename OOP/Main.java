
class Programming {

    String languageName;
    String creator;

    public void setData(String languageName, String creator) {
        this.languageName = languageName;
        this.creator = creator;
    }

    public void display() {
        System.out.println(this.languageName + " Programming");
    }
}

class Java extends Programming {

    double version;

    public void setJavaData(double version) {
        this.version = version;
    }

    @Override
    public void display() {
        super.display();
    }
}

class Python extends Java {

    String paradigm;

    public void setPythonData(String paradigm) {
        this.paradigm = paradigm;
    }

    public void display() {
        super.display();
    }
}

public class Main {

    public static void main(String[] args) {

        Programming p = new Programming();
        p.setData("Basic", "unknown");
        p.display();

        Java j = new Java();
        j.setData("Java", "unknown");
        j.display();

        Python py = new Python();
        py.setData("Python", "unknown");
        py.display();
    }
}
