# Version 1 — Java Only (ArrayList CRUD)

## Run
```
cd src
javac *.java
java Main
```

## Files
- `Employee.java` — the model (constructor, encapsulated fields, validation in `setSalary`)
- `EmployeeManager.java` — holds `ArrayList<Employee>`, does add/find/update/delete
- `Main.java` — console menu loop; all user input is guarded with try/catch

## What to point at while explaining
- **Classes/Objects**: `Employee` is the class, each `new Employee(...)` is an object
- **Constructors**: `Employee(int id, String name, String department, double salary)`
- **Encapsulation**: private fields + public getters/setters, validation in `setSalary`
- **ArrayList**: `List<Employee> employees = new ArrayList<>()` in `EmployeeManager`
- **Loops**: `for (Employee e : employees)` in `findById` and `listEmployees`
- **Methods**: CRUD broken into `addEmployee`, `findById`, `updateEmployee`, `deleteEmployee`
- **Exception handling**: `readInt`/`readDouble` throw `IllegalArgumentException` on bad input; `Main`'s loop catches it so the app never crashes
