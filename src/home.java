import java.sql.*;
import java.util.Scanner;

public class home {

    static Scanner sc = new Scanner(System.in);

    // JDBC Connection Method
    public static Connection getConnection() {
        Connection con = null;

        try {
            String url = "jdbc:mysql://localhost:3306/tasktracker";
            String user = "root";
            String password = "password"; // change if needed

            con = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Personal Task Tracker ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addTask();
                    break;

                case 2:
                    viewTasks();
                    break;

                case 3:
                    markCompleted();
                    break;

                case 4:
                    deleteTask();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // Add Task
    public static void addTask() {
        try {
            Connection con = getConnection();

            System.out.print("Enter task title: ");
            String title = sc.nextLine();

            String sql = "INSERT INTO tasks(title,status) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, title);
            ps.setString(2, "Pending");

            ps.executeUpdate();

            System.out.println("Task Added Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Tasks
    public static void viewTasks() {
        try {
            Connection con = getConnection();

            String sql = "SELECT * FROM tasks";
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID | Title | Status");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Mark Task Completed
    public static void markCompleted() {
        try {
            Connection con = getConnection();

            System.out.print("Enter Task ID: ");
            int id = sc.nextInt();

            String sql = "UPDATE tasks SET status='Completed' WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Task marked as completed!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Task
    public static void deleteTask() {
        try {
            Connection con = getConnection();

            System.out.print("Enter Task ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM tasks WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Task deleted!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}