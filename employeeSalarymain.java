import java.util.*;

public class employeeSalarymain {
    public static Employee getEmployeeDetails () {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter id: ");
        int id = scn.nextInt();

        System.out.println("Enter name: ");
        String name = scn.next();

        System.out.println("Enter salary: ");
        double salary = scn.nextDouble();

        Employee emp = new Employee();
        emp.setEmployeeid(id);
        emp.setEmployeename(name);
        emp.setSalary(salary);
        return emp;
    }

    public static int getPFPercentage() {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter PF percentage: ");
        int percentage = scn.nextInt();
        return percentage;
    }

    public static void main(String[] args) {
        Employee emp = getEmployeeDetails();
        int pf = getPFPercentage();

        emp.claculateNetsalary(pf);
        
        System.out.println("Employee id: " + emp.getEmployeeid());
        System.out.println("Employee name: " + emp.getEmployeename());
        System.out.println("Employee salary: " + emp.getSalary());
        System.out.println("Employee net salary: " + emp.getNetSalary());
    }

    
}

 class Employee {
    private String name;
    private int id;
    private double salary;
    private double netSalary;

    public int getEmployeeid() {
        return id;
    }

    public void setEmployeeid(int id) {
        this.id = id;
    }

    public String getEmployeename() {
        return name;
    }

    public void setEmployeename(String name) {
        this.name = name;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public void claculateNetsalary(int percentage) {
        double pfAmount = (salary * percentage) / 100;
        this.netSalary = salary - pfAmount;
    }

    
}
