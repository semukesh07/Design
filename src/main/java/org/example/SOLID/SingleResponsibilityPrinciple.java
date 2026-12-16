package org.example.SOLID;

class EmployeeSalary {

    private String name;
    private double baseSalary;

     EmployeeSalary(String name , double baseSalary){
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName(){return name; }
    public double getSalary(){return baseSalary;}
}

class SalaryCalculator{
    public double calculateSalary(double baseSalary){
        return baseSalary * 1.10;
    }
}


class PaySlipGeneration{

    public String generatePayslip(String name , double salary)
    {
        return "Payslip: " + name + " : " + salary;
    }
}

class Save{

    public void save(String paySlipData){
        System.out.println("Saving payslip data to DB .. " + paySlipData);
    }
}

class SendNotification {

    public void sendEmail(String user){
        System.out.println("Sending mail to a user " +  user );
    }
}

public class SingleResponsibilityPrinciple {

    static void main(){

       EmployeeSalary employee = new EmployeeSalary("Mukesh" , 1000);
       double salary = new SalaryCalculator().calculateSalary(employee.getSalary());

       String paySlipData = new PaySlipGeneration().generatePayslip(employee.getName(),salary);
       System.out.println(paySlipData);

       new Save().save(paySlipData);
       new SendNotification().sendEmail(employee.getName());

    }



}
