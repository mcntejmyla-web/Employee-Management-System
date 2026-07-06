import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class EmployeeManagementSystem {

    private ArrayList<Employee> employeeList;
    private HashMap<String, Employee> employeeMap;
    private Scanner sc;

    public EmployeeManagementSystem() {
        employeeList = new ArrayList<>();
        employeeMap = new HashMap<>();
        sc = new Scanner(System.in);
    }

    // Add Employee
    public void addEmployee() {

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        if (employeeMap.containsKey(id)) {
            System.out.println("Employee ID already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Position: ");
        String position = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Joining Date: ");
        String joinDate = sc.nextLine();

        Employee employee = new Employee(
                id,
                name,
                department,
                position,
                salary,
                joinDate
        );

        employeeList.add(employee);
        employeeMap.put(id, employee);

        System.out.println("\nEmployee Added Successfully!");
    }

    // View All Employees
    public void viewEmployees() {

        if (employeeList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        for (Employee employee : employeeList) {
            System.out.println(employee);

        }
    }
    // Search Employee
    public void searchEmployee() {

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        if (employeeMap.containsKey(id)) {
            System.out.println(employeeMap.get(id));
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    // Update Employee
    public void updateEmployee() {

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        if (!employeeMap.containsKey(id)) {
            System.out.println("Employee Not Found!");
            return;
        }

        Employee employee = employeeMap.get(id);

        System.out.print("Enter New Name: ");
        employee.setName(sc.nextLine());

        System.out.print("Enter New Department: ");
        employee.setDepartment(sc.nextLine());

        System.out.print("Enter New Position: ");
        employee.setPosition(sc.nextLine());

        System.out.print("Enter New Salary: ");
        employee.setSalary(sc.nextDouble());
        sc.nextLine();

        System.out.print("Enter New Join Date: ");
        employee.setJoinDate(sc.nextLine());

        System.out.println("Employee Updated Successfully!");
    }

    // Delete Employee
    public void deleteEmployee() {

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        if (!employeeMap.containsKey(id)) {
            System.out.println("Employee Not Found!");
            return;
        }

        Employee employee = employeeMap.get(id);

        employeeList.remove(employee);
        employeeMap.remove(id);

        System.out.println("Employee Deleted Successfully!");
    }
    // Total Employees
    public void totalEmployees() {
        System.out.println("Total Employees : " + employeeList.size());
    }

    // Search by Department
    public void searchByDepartment() {

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        boolean found = false;

        for (Employee employee : employeeList) {

            if (employee.getDepartment().equalsIgnoreCase(department)) {
                System.out.println(employee);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Employees Found.");
        }
    }

    // Highest Salary
    public void highestSalary() {

        if (employeeList.isEmpty()) {
            System.out.println("No Employees Found.");
            return;
        }

        Employee highest = employeeList.get(0);

        for (Employee employee : employeeList) {

            if (employee.getSalary() > highest.getSalary()) {
                highest = employee;
            }
        }

        System.out.println("\nHighest Salary Employee");
        System.out.println(highest);
    }

    // Get Employee List
    public ArrayList<Employee> getEmployeeList() {
        return employeeList;
    }

    // Get Employee Map
    public HashMap<String, Employee> getEmployeeMap() {
        return employeeMap;
    }

}
