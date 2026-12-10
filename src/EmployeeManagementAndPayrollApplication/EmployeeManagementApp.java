package EmployeeManagementAndPayrollApplication;

import java.util.Scanner;

public class EmployeeManagementApp {

         private final int CAPACITY = 100;

         private Employee[] employees = new Employee[CAPACITY];

         private int empCount = 0;

         private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EmployeeManagementApp app = new EmployeeManagementApp();
        app.startApplication();
    }

    public void startApplication() {
        int choice = 0;

        do {
            System.out.println("================= Employee Management Application ================");
            System.out.println("1. Add Full-Time Employee");
            System.out.println("2. Add Contract Employee");
            System.out.println("3. View All Employees");
            System.out.println("4. Search Employee by ID");
            System.out.println("5. Calculate Employee Monthly Pay");
            System.out.println("6. Display Total Employee Count");
            System.out.println("7. Exit");

            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;

                case 2:
                    addContractEmplyoee();
                    break;

                case 3:
                    viewAllEmployees();
                    break;

                case 4:
                    searchEmployee();
                    break;

                case 5:
                    calculatePayroll();
                    break;

                case 6:
                    displayEmployeeCount();
                    break;

                case 7:
                    System.out.println("Thank you for using Employee Management System!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }while (choice != 7);
    }

//    check capacity
    private boolean hasCapacity() {
        if(empCount == CAPACITY) {
            System.out.println("Employee Management Application has capacity");
            return false;
        }
        return true;
    }

    private boolean isDuplicateId(int emplId) {

        for(int i=0; i<empCount; i++){

            if(employees[i].getEmpId() == emplId){
                return true;
            }
        }
        return false;
    }

//    add fulltime emp
    public void addFullTimeEmployee() {
        if(!hasCapacity()) {
            return;
        }

        System.out.println("Add Full-Time Employee");

        int empId = readPositiveId();

        if(isDuplicateId(empId)) {
            System.out.println("Employee already exists");
            return;
        }

        String name = readString("Enter Employee name : ");

        String department = readString("Enter department: ");

        double basicSalary = readNonNegativeDouble("Enter basic salary: ");

        double hraPercentage = readHraPercentage();

        double otherAllowance = readNonNegativeDouble("Enter other allowance: ");

        employees[empCount] = new FullTimeEmployee(
                empId, name, department, basicSalary,
                hraPercentage, otherAllowance
        );

        empCount++;

        System.out.println("Full-Time Employee added successfully!");
    }

//    add contract emp
    public void addContractEmplyoee() {

        if(!hasCapacity()) {
            return;
        }

        System.out.println("Add Contract Employee");

        int id =readPositiveId();

        if(isDuplicateId(id)) {
            System.out.println("Employee already exists");
            return;
        }

        String name = readString("Enter employee name: ");

        String department = readString("Enter department: ");

        double dailyRate = readNonNegativeDouble("Enter daily rate: ");

        int payableDays = readPayableDays();

        employees[empCount] = new ContractEmployee(
                id, name, department, dailyRate, payableDays
        );

        empCount++;

        System.out.println("Contract Employee added successfully!");
    }

    // View all employees
    private void viewAllEmployees() {

        if (empCount == 0) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("\n========== ALL EMPLOYEES ==========");

        for (int i = 0; i < empCount; i++) {

            System.out.println("\nEmployee " + (i + 1));

            employees[i].displayDetails();

            if (employees[i] instanceof FullTimeEmployee) {

                ((FullTimeEmployee) employees[i]).displayFullTimeEmployeeDetails();

            } else if (employees[i] instanceof ContractEmployee) {

                ((ContractEmployee) employees[i]).displayContractEmployeeDetails();
            }

            System.out.println("-----------------------------------");
        }
    }

    // Search employee by ID
    private void searchEmployee() {

        if (empCount == 0) {
            System.out.println("No employee records available.");
            return;
        }

        int id = readPositiveId();

        Employee employee = findEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee ID not found!");
            return;
        }

        System.out.println("\nEmployee found:");

        employee.displayDetails();

        if (employee instanceof FullTimeEmployee) {

            ((FullTimeEmployee) employee).displayFullTimeEmployeeDetails();

        } else if (employee instanceof ContractEmployee) {

            ((ContractEmployee) employee).displayContractEmployeeDetails();
        }
    }

    // Find employee using ID
    private Employee findEmployeeById(int id) {

        for (int i = 0; i < empCount; i++) {

            if (employees[i].getEmpId() == id) {
                return employees[i];
            }
        }

        return null;
    }

    // Calculate employee monthly pay
    private void calculatePayroll() {

        if (empCount == 0) {
            System.out.println("No employee records available.");
            return;
        }

        int id = readPositiveId();

        Employee employee = findEmployeeById(id);

        if (employee == null) {
            System.out.println("Employee ID not found!");
            return;
        }

        System.out.println("\nEmployee Name: " + employee.getName());

        System.out.println("Monthly Pay: "
                + employee.calculateMonthlyPay());
    }

    // Display employee count
    private void displayEmployeeCount() {

        System.out.println("Total Employees: " + empCount);
    }

//    String input
    private String readString(String message) {

        String value;

        do {
            System.out.print(message);

            value = sc.nextLine().trim();

            if (value.isEmpty()) {
                System.out.println("Input cannot be blank. Try again.");
            } else if (!value.matches("[a-zA-Z]+")) {
                System.out.println("Invalid input. Try again.should be String");
                value = "";
            }

        } while (value.isEmpty());

        return value;
    }

    // Read non-blank text
    private String readText(String message) {

        String value;

        do {
            System.out.print(message);

            value = sc.nextLine().trim();

            if (value.isEmpty()) {
                System.out.println("Input cannot be blank. Try again.");
            }

        } while (value.isEmpty());

        return value;
    }

//    read positive emp ID
    public int readPositiveId() {
        int id  ;

        do {

            System.out.println("Enter Employee ID");
            id = readInt("Enter Employee ID: ");

            if(id<=0){
                System.out.println("Employee ID must be a positive integer");
            }
        }while (id<=0);

        return id;
    }

    // Read non-negative double
    private double readNonNegativeDouble(String message) {

        double value;

        do {
            value = readDouble(message);

            if (value < 0) {
                System.out.println("Value cannot be negative.");
            }

        } while (value < 0);

        return value;
    }

    // Read HRA percentage between 0 and 100
    private double readHraPercentage() {

        double hra;

        do {
            hra = readDouble("Enter HRA percentage (0-100): ");

            if (hra < 0 || hra > 100) {
                System.out.println("HRA must be between 0 and 100.");
            }

        } while (hra < 0 || hra > 100);

        return hra;
    }

    // Read payable days between 0 and 31
    private int readPayableDays() {

        int days;

        do {
            days = readInt("Enter payable days (0-31): ");

            if (days < 0 || days > 31) {
                System.out.println("Payable days must be between 0 and 31.");
            }

        } while (days < 0 || days > 31);

        return days;
    }

    // Read integer with exception handling
    private int readInt(String message) {

        while (true) {

            try {
                System.out.print(message);

                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // Read double with exception handling
    private double readDouble(String message) {

        while (true) {

            try {
                System.out.print(message);

                return Double.parseDouble(sc.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid numeric value.");
            }
        }
    }
}
