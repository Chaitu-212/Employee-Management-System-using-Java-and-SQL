# Version 2 — Java + MySQL (JDBC CRUD)

## Setup
1. Have MySQL running locally.
2. Run `schema.sql` (creates `company_db` and the `employee` table):
   ```
   mysql -u root -p < schema.sql
   ```
3. Edit `src/DBConnection.java` with your MySQL username/password.
4. Download the MySQL Connector/J jar (mysql-connector-j-x.x.x.jar) from
   https://dev.mysql.com/downloads/connector/j/ — needed at runtime only, not for compiling.

## Compile & Run
```
cd src
javac *.java
java -cp .:/path/to/mysql-connector-j-x.x.x.jar Main
```
(On Windows, use `;` instead of `:` in the classpath.)

## Files
- `schema.sql` — creates the database + `employee` table
- `Employee.java` — same model shape as v1, plus a no-id constructor for inserts
- `DBConnection.java` — one method, returns a `Connection` via `DriverManager`
- `EmployeeDAO.java` — all SQL lives here: every query uses `PreparedStatement` (no string-concatenated SQL, so no SQL injection)
- `Main.java` — same console menu as v1; `SQLException` is caught separately from other exceptions

## What to point at while explaining
- **SQL**: `schema.sql` — table definition
- **JDBC**: `DBConnection.getConnection()` → `DriverManager`
- **CRUD**: each DAO method maps 1:1 to an SQL statement (INSERT/SELECT/UPDATE/DELETE)
- **PreparedStatement**: every method in `EmployeeDAO` — `?` placeholders, `ps.setX(...)`
- **Database connectivity**: try-with-resources on `Connection`/`PreparedStatement`/`ResultSet` so connections always close, even on error

## v1 → v2 migration story (good talking point)
`Employee.java` barely changes. `EmployeeManager` (ArrayList) is swapped for `EmployeeDAO` (JDBC),
but it exposes almost the same method signatures — `Main.java` is nearly identical between the
two versions. That's the point to make: the CRUD *shape* doesn't change, only *where the data lives*.
