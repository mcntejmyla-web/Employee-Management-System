import java.io.*;
import java.util.ArrayList;

public class EmployeeFileHandler {

    private static final String FILE_NAME = "employees.txt";

    // Save Employees
    public static void saveEmployees(ArrayList<Employee> employeeList) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Employee employee : employeeList) {

                writer.write(
                        employee.getId() + "," +
                                employee.getName() + "," +
                                employee.getDepartment() + "," +
                                employee.getPosition() + "," +
                                employee.getSalary() + "," +
                                employee.getJoinDate()
                );

                writer.newLine();
            }

            System.out.println("Employees saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving employees.");
        }
    }

    // Load Employees
    public static ArrayList<Employee> loadEmployees() {

        ArrayList<Employee> employeeList = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return employeeList;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Employee employee = new Employee(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        Double.parseDouble(data[4]),
                        data[5]
                );

                employeeList.add(employee);
            }

        } catch (IOException e) {
            System.out.println("Error loading employees.");
        }

        return employeeList;
    }
}