class Employee{
    public  void calculateSalary(){
        System.out.println("The salary depend on the employee role");

    }
}
class Manager extends Employee{
    double salary= 50000.0;
    @Override
    public void calculateSalary(){
        double bonus = salary*0.15;
        double finalSalary= salary+bonus;
        System.out.println("Manager salary is "+finalSalary);
    }
}
class Developer extends Employee{
    double salary= 40000.0;
    @Override
    public void calculateSalary(){
        double bonus = salary*0.10;
        double finalSalary= salary+bonus;
        System.out.println("Developer salary is "+finalSalary);
    }
}
class Intern extends Employee{
    double salary= 20000.0;
    @Override
    public void calculateSalary(){
        System.out.println("Intern salary is "+salary);
    }
}

public class task4 {
    public static void main(String[] args){
        Employee m = new Manager();
        Employee d = new Developer();
        Employee i = new Intern();
        m.calculateSalary();
        d.calculateSalary();
        i.calculateSalary();
    }
}
