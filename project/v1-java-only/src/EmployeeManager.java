import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
    private List<Employee> employees = new ArrayList<>();
    private int nextId = 1;

    // CREATE
    public Employee addEmployee(String name, String department, double salary) {
        Employee emp = new Employee(nextId++, name, department, salary);
        employees.add(emp);
        return emp;
    }

    // READ (all)
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // READ (one)
    public Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null; // not found
    }

    // UPDATE
    public boolean updateEmployee(int id, String name, String department, Double salary) {
        Employee emp = findById(id);
        if (emp == null) {
            return false;
        }
        if (name != null) emp.setName(name);
        if (department != null) emp.setDepartment(department);
        if (salary != null) emp.setSalary(salary);
        return true;
    }

    // DELETE
    public boolean deleteEmployee(int id) {
        Employee emp = findById(id);
        if (emp == null) {
            return false;
        }
        employees.remove(emp);
        return true;
    }

    public int count() {
        return employees.size();
    }
}
