import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // CREATE
    public Employee addEmployee(Employee emp) throws SQLException {
        String sql = "INSERT INTO employee (name, department, salary) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    emp.setId(keys.getInt(1));
                }
            }
        }
        return emp;
    }

    // READ (all)
    public List<Employee> getAllEmployees() throws SQLException {
        String sql = "SELECT id, name, department, salary FROM employee ORDER BY id";
        List<Employee> list = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    // READ (one)
    public Employee findById(int id) throws SQLException {
        String sql = "SELECT id, name, department, salary FROM employee WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    // UPDATE
    public boolean updateEmployee(int id, String name, String department, Double salary) throws SQLException {
        Employee existing = findById(id);
        if (existing == null) {
            return false;
        }
        String newName = (name != null) ? name : existing.getName();
        String newDept = (department != null) ? department : existing.getDepartment();
        double newSalary = (salary != null) ? salary : existing.getSalary();

        String sql = "UPDATE employee SET name = ?, department = ?, salary = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newName);
            ps.setString(2, newDept);
            ps.setDouble(3, newSalary);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Employee mapRow(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("department"),
                rs.getDouble("salary")
        );
    }
}
