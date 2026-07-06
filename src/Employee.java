public class Employee {

    private String id;
    private String name;
    private String department;
    private String position;
    private double salary;
    private String joinDate;

    // Parameterized Constructor
    public Employee(String id, String name, String department,
                    String position, double salary, String joinDate) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.joinDate = joinDate;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public String getJoinDate() {
        return joinDate;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setJoinDate(String joinDate) {
        this.joinDate = joinDate;
    }

    @Override
    public String toString() {
        return "Employee ID : " + id +
                "\nName       : " + name +
                "\nDepartment : " + department +
                "\nPosition   : " + position +
                "\nSalary     : " + salary +
                "\nJoin Date  : " + joinDate +
                "\n------------------------------";
    }
}