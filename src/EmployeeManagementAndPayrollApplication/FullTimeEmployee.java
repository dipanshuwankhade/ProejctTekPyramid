package EmployeeManagementAndPayrollApplication;

public class FullTimeEmployee extends Employee {
    private double baseSalary;
    private double hraPercentage;
    private double otherAllowance;

    public FullTimeEmployee(int empId, String name, String department, double baseSalary, double hraPercentage, double otherAllowance) {
        super(empId,name,department);
        this.baseSalary = baseSalary;

//        hraPercentage
        if (hraPercentage < 0 || hraPercentage > 100){
            throw new IllegalArgumentException(hraPercentage+" hraPercentage must be between 0 and 100");
        }else {
            this.hraPercentage = hraPercentage;
        }

        this.otherAllowance = otherAllowance;
    }

    public double calculateMonthlyPay() {

        double hraAmount = baseSalary * hraPercentage / 100 ;

        return baseSalary + hraAmount + otherAllowance;
    }

    public void displayFullTimeEmployeeDetails() {
        System.out.println("=================Full Time Employee Details=====================");
        super.displayDetails();
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Hra Percentage: " + hraPercentage);
        System.out.println("Other Allowance: " + otherAllowance);
        System.out.println("Monthly Pay: " + calculateMonthlyPay());
    }
}
