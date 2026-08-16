public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    // Constructor used when inserting a new row (no id yet)
    public Employee(String name, String department, double salary) {
        this(-1, name, department, salary);
    }

    // Constructor used when reading a row back from the DB
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return String.format("ID: %-4d Name: %-15s Dept: %-12s Salary: %.2f",
                id, name, department, salary);
    }
}
