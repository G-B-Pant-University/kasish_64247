import java.util.Scanner;

class Employee {
    int empId;
    String name;
    String department;

    Employee(int empId, String name, String department) {
        this.empId = empId;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    double calculateSalary() {
        return 0.0;
    }
}

class FullTimeEmployee extends Employee {
    double baseSalary;
    double bonus;

    FullTimeEmployee(int empId, String name, String department, double baseSalary, double bonus) {
        super(empId, name, department);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return baseSalary + bonus;
    }

    @Override
    void display() {
        System.out.println("\nFull Time Employee");
        super.display();
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class PartTimeEmployee extends Employee {
    double hoursWorked;
    double hourlyRate;

    PartTimeEmployee(int empId, String name, String department,
                     double hoursWorked, double hourlyRate) {

        super(empId, name, department);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    void display() {
        System.out.println("\nPart Time Employee");
        super.display();
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class lab3m{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("FULL TIME EMPLOYEE DETAILS");

        System.out.print("Enter Employee ID: ");
        int id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name1 = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept1 = sc.nextLine();

        System.out.print("Enter Base Salary: ");
        double baseSalary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();

        FullTimeEmployee f1 = new FullTimeEmployee(
            id1, name1, dept1, baseSalary, bonus
        );

        System.out.println("\nPART TIME EMPLOYEE DETAILS");

        System.out.print("Enter Employee ID: ");
        int id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name2 = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept2 = sc.nextLine();

        System.out.print("Enter Hours Worked: ");
        double hours = sc.nextDouble();

        System.out.print("Enter Hourly Rate: ");
        double rate = sc.nextDouble();

        PartTimeEmployee p1 = new PartTimeEmployee(
            id2, name2, dept2, hours, rate
        );

        System.out.println("\nPAYROLL DETAILS");

        f1.display();
        p1.display();

        sc.close();
    }
}