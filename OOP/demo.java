class Employee{
    int id;
    double performanceScore;
    
    Employee(int id, double performanceScore){
        this.id=id;
        this.performanceScore=performanceScore;
    }
    double monthlySalary(){
        return performanceScore * 1.0;
    }
    public void printid(){
        System.out.println(id);
    }
}
}
class SystemAnalyst extends Employee{
    double basic,bonus;
    int id;
    super.id=20;//to call super class variable
    
    public void printid(){
        System.out.println(id);
        super.printid();//to call super class method
    }
    
    SystemAnalyst(int id, double performanceScore,double basic,double bonus){
        super(id,performanceScore );
        this.basic=basic;
        this.bonus=bonus;
        
    }
  double monthlySalary(){
        return basic+  bonus *(performanceScore * 1.0);
    }  
    double monthlySalary(int extrahrs){
        return basic+  bonus *(performanceScore * 1.0) * extrahrs*3000;
    } 
}

class Main {
    public static void main(String[] args) {
        Employee ob= new Employee(1001,5.0);
        SystemAnalyst ob1= new SystemAnalyst(1002, 200.00,50000.00,14000.00);
        ob1.monthlySalary();
        ob1.monthlySalary(10);
        
        Employee ob1= new SystemAnalyst();
        ob1.monthlySalary();
    }
}