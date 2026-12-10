package EmployeeManagementAndPayrollApplication;

public class ContractEmployee extends Employee {

    private double dailyRate;
    private int payableDays;

    ContractEmployee(int empId, String name, String department, double dailyRate, int payableDays) {
        super(empId, name, department);
        this.dailyRate = dailyRate;

//        payableDays
        if(payableDays >= 0 && payableDays <= 31) {
            this.payableDays = payableDays;
        }else if(payableDays > 30 || payableDays < 0) {
            throw new IllegalArgumentException("Payable Days "+payableDays +" must be between 0 and 31");
        }

    }
    public double getDailyRate() {
        return dailyRate;
    }

    public int getPayableDays() {
        return payableDays;
    }

    public double calculateMonthlyPay()
    {
        return payableDays * dailyRate;
    }

    public void displayContractEmployeeDetails()
    {

        System.out.println("=====================Contract Employee Details =======================");
        super.displayDetails();

        System.out.println("Daily Rate: " + dailyRate);
        System.out.println("Payable Days: " + payableDays);
        System.out.println("Monthly Pay: " + calculateMonthlyPay());
    }

}
