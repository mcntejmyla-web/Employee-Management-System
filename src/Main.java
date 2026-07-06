import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeManagementSystem system = new EmployeeManagementSystem();

        while (true) {

            System.out.println("\n=================================");
            System.out.println(" EMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Total Employees");
            System.out.println("7. Search by Department");
            System.out.println("8. Highest Salary");
            System.out.println("9. Save Employees");
            System.out.println("10. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    system.addEmployee();
                    break;

                case 2:
                    system.viewEmployees();
                    break;

                case 3:
                    system.searchEmployee();
                    break;

                case 4:
                    system.updateEmployee();
                    break;

                case 5:
                    system.deleteEmployee();
                    break;

                case 6:
                    system.totalEmployees();
                    break;

                case 7:
                    system.searchByDepartment();
                    break;

                case 8:
                    system.highestSalary();
                    break;

                case 9:
                    EmployeeFileHandler.saveEmployees(system.getEmployeeList());
                    break;

                case 10:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}