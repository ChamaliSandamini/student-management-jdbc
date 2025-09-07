// import java.sql.*;
// import java.util.Scanner;

// public class StudentManagementSystem {

//     // Database credentials
//     static final String DB_URL = "jdbc:mysql://localhost:3306/school";
//     static final String USER = "root";
//     static final String PASS = ""; 

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int choice;

//         do {
//             System.out.println("\n=== Student Management System ===");
//             System.out.println("1. Add Student");
//             System.out.println("2. View All Students");
//             System.out.println("3. Update Student");
//             System.out.println("4. Delete Student");
//             System.out.println("5. Exit");
//             System.out.print("Enter choice: ");
//             choice = sc.nextInt();

//             switch (choice) {
//                 case 1: addStudent(); break;
//                 case 2: viewStudents(); break;
//                 case 3: updateStudent(); break;
//                 case 4: deleteStudent(); break;
//                 case 5: System.out.println("Goodbye!"); break;
//                 default: System.out.println("Invalid choice.");
//             }
//         } while (choice != 5);

//         sc.close();
//     }

//     // --- CRUD Operations ---
//     static void addStudent() {
//         try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//              Scanner sc = new Scanner(System.in)) {

//             System.out.print("Enter name: ");
//             String name = sc.nextLine();
//             System.out.print("Enter age: ");
//             int age = sc.nextInt();
//             sc.nextLine(); // consume newline
//             System.out.print("Enter grade: ");
//             String grade = sc.nextLine();

//             String sql = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
//             PreparedStatement stmt = conn.prepareStatement(sql);
//             stmt.setString(1, name);
//             stmt.setInt(2, age);
//             stmt.setString(3, grade);

//             stmt.executeUpdate();
//             System.out.println("Student added!");
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }

//     static void viewStudents() {
//         try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//              Statement stmt = conn.createStatement()) {

//             ResultSet rs = stmt.executeQuery("SELECT * FROM students");
//             while (rs.next()) {
//                 System.out.printf("%d | %s | %d | %s%n",
//                         rs.getInt("id"),
//                         rs.getString("name"),
//                         rs.getInt("age"),
//                         rs.getString("grade"));
//             }
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }

//     static void updateStudent() {
//         try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//              Scanner sc = new Scanner(System.in)) {

//             System.out.print("Enter student ID to update: ");
//             int id = sc.nextInt();
//             sc.nextLine(); // consume newline

//             System.out.print("Enter new grade: ");
//             String grade = sc.nextLine();

//             String sql = "UPDATE students SET grade=? WHERE id=?";
//             PreparedStatement stmt = conn.prepareStatement(sql);
//             stmt.setString(1, grade);
//             stmt.setInt(2, id);

//             int rows = stmt.executeUpdate();
//             if (rows > 0) System.out.println("Student updated!");
//             else System.out.println("No student found with that ID.");
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }

//     static void deleteStudent() {
//         try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
//              Scanner sc = new Scanner(System.in)) {

//             System.out.print("Enter student ID to delete: ");
//             int id = sc.nextInt();

//             String sql = "DELETE FROM students WHERE id=?";
//             PreparedStatement stmt = conn.prepareStatement(sql);
//             stmt.setInt(1, id);

//             int rows = stmt.executeUpdate();
//             if (rows > 0) System.out.println("Student deleted!");
//             else System.out.println("No student found with that ID.");
//         } catch (SQLException e) {
//             e.printStackTrace();
//         }
//     }
// }


import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    static final String DB_URL = "jdbc:mysql://localhost:3306/school?useSSL=false&serverTimezone=UTC";
    static final String USER = "root";
    static final String PASS = ""; // XAMPP default

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
            return;
        }

        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } else {
                System.out.println("Invalid input! Please enter a number 1-5.");
                sc.nextLine(); // discard invalid input
                continue;
            }

            switch (choice) {
                case 1: addStudent(sc); break;
                case 2: viewStudents(); break;
                case 3: updateStudent(sc); break;
                case 4: deleteStudent(sc); break;
                case 5: System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }

    static void addStudent(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter grade: ");
            String grade = sc.nextLine();

            String sql = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setInt(2, age);
            stmt.setString(3, grade);

            stmt.executeUpdate();
            System.out.println("Student added!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void viewStudents() {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("grade"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void updateStudent(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            System.out.print("Enter student ID to update: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            System.out.print("Enter new grade: ");
            String grade = sc.nextLine();

            String sql = "UPDATE students SET grade=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, grade);
            stmt.setInt(2, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("Student updated!");
            else System.out.println("No student found with that ID.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void deleteStudent(Scanner sc) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {

            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int rows = stmt.executeUpdate();
            if (rows > 0) System.out.println("Student deleted!");
            else System.out.println("No student found with that ID.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
