package Employee_Payroll_Management_System;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        PayrollManager manager=new PayrollManager();

        while (true){
            System.out.println("\n======PAYROLL MANAGEMENT SYSTEM======");
            System.out.println("1. Add Employee");
            System.out.println("2. Generate Salary Slip");
            System.out.println("3. List All Employee");
            System.out.println("4. Exit");

            System.out.println("Choose: ");
            int choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Employee ID:");
                    int id=sc.nextInt();

                    System.out.println("Enter Name:");
                    String name=sc.next();

                    System.out.println("Enter Basic Salary:");
                    double salary=sc.nextDouble();

                    Employee e=new Employee(id,name,salary);
                    manager.addEmployee(e);
                    break;

                case 2:
                    System.out.println("Enter Employee ID to generate slip:");

                    int empId=sc.nextInt();
                    manager.generateSalarySlip(empId);
                    break;

                case 3:
                    manager.listEmployee();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
