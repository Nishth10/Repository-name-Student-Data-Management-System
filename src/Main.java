import java.sql.*;
import java.util.Scanner;

public class Main {

    static final String DB_URL = "jdbc:sqlite:students.db";

    public static void main(String[] args) {

        createTable();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                addStudent(sc);
            } else if (choice == 2) {
                viewStudents();
            } else if (choice == 3) {
                deleteStudent(sc);
            } else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    static void createTable() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String query = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT)";
            Statement stmt = conn.createStatement();
            stmt.execute(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void addStudent(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            String query = "INSERT INTO students (name) VALUES (?)";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, name);

            stmt.executeUpdate();
            System.out.println("Student added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void viewStudents() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {

            String query = "SELECT * FROM students";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n--- Students ---");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " + rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void deleteStudent(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {

            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            String query = "DELETE FROM students WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();

            if (rows > 0)
                System.out.println("Deleted!");
            else
                System.out.println("Student not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
