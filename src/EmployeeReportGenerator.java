import java.util.ArrayList;

public class EmployeeReportGenerator {

    // Display Total Employees
    public static void displayTotalEmployees(ArrayList<Employee> employeeList) {

        System.out.println("\n========== REPORT ==========");
        System.out.println("Total Employees : " + employeeList.size());
    }

    // Display Highest Salary
    public static void displayHighestSalary(ArrayList<Employee> employeeList) {

        if (employeeList.isEmpty()) {
            System.out.println("No Employees Available.");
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

    // Display Department Wise Employees
    public static void displayDepartmentWise(ArrayList<Employee> employeeList, String department) {

        boolean found = false;

        System.out.println("\nEmployees in Department : " + department);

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
}