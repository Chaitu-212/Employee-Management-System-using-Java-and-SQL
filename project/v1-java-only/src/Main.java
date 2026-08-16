import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private static EmployeeManager manager = new EmployeeManager();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1": createEmployee(); break;
                    case "2": listEmployees(); break;
                    case "3": updateEmployee(); break;
                    case "4": deleteEmployee(); break;
                    case "5": running = false; break;
                    default: System.out.println("Invalid option, try again.");
                }
            } catch (Exception e) {
                // Exception handling: never crash the app on bad input
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Employee CRUD (v1: ArrayList) ---");
        System.out.println("1. Add Employee");
        System.out.println("2. List Employees");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Exit");
        System.out.print("Choose: ");
    }

    private static void createEmployee() {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Department: ");
        String dept = sc.nextLine().trim();
        System.out.print("Salary: ");
        double salary = readDouble();

        Employee e = manager.addEmployee(name, dept, salary);
        System.out.println("Added: " + e);
    }

    private static void listEmployees() {
        List<Employee> all = manager.getAllEmployees();
        if (all.isEmpty()) {
            System.out.println("No employees yet.");
            return;
        }
        for (Employee e : all) {
            System.out.println(e);
        }
    }

    private static void updateEmployee() {
        System.out.print("Employee ID to update: ");
        int id = readInt();

        System.out.print("New name (blank = skip): ");
        String name = sc.nextLine().trim();
        System.out.print("New department (blank = skip): ");
        String dept = sc.nextLine().trim();
        System.out.print("New salary (blank = skip): ");
        String salaryStr = sc.nextLine().trim();

        Double salary = salaryStr.isEmpty() ? null : Double.parseDouble(salaryStr);
        boolean ok = manager.updateEmployee(
                id,
                name.isEmpty() ? null : name,
                dept.isEmpty() ? null : dept,
                salary
        );
        System.out.println(ok ? "Updated." : "Employee not found.");
    }

    private static void deleteEmployee() {
        System.out.print("Employee ID to delete: ");
        int id = readInt();
        boolean ok = manager.deleteEmployee(id);
        System.out.println(ok ? "Deleted." : "Employee not found.");
    }

    private static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid whole number.");
        }
    }

    private static double readDouble() {
        try {
            return Double.parseDouble(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }
}
