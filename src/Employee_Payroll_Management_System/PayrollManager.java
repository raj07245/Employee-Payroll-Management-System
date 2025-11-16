package Employee_Payroll_Management_System;

import java.util.ArrayList;

public class PayrollManager {
    private ArrayList<Employee> employees=new ArrayList<>();

    public void addEmployee(Employee e){
        employees.add(e);
        System.out.println("Employee Added Successfully!");
    }

    public void listEmployee(){
        if (employees.isEmpty()){
            System.out.println("No Employee Found!");
        }else{
            for (Employee e:employees){
                System.out.println("ID: "+e.getId()+" | Name: "+e.getName());
            }
        }
    }

    public void generateSalarySlip(int id){
        for (Employee e:employees){
            if (e.getId()==id){
                double basic=e.getBasicSalary();
                double hra=basic*0.20;
                double da=basic*0.10;
                double pf=basic*0.05;

                double netSalary=basic+hra+da-pf;

                System.out.println("\n===Salary Slip===");
                System.out.println("Name: "+ e.getName());
                System.out.println("Basic Salary: "+basic);
                System.out.println("HRA: "+hra);
                System.out.println("DS: "+da);
                System.out.println("PF Deduction: "+pf);
                System.out.println("====================");
                System.out.println("Net Salary: "+netSalary);
                return;
            }
        }
        System.out.println("Employee not found!");
    }
}
