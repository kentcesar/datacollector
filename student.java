import java.sql.*;
import java.util.Scanner;

public class student {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String url = "jdbc:mysql://localhost:3306/data_collector";
        String user = "root";
        String password = "";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, user, password);
            
            System.out.println("=== Existing Students in Database ===");
            String selectQuery = "SELECT id, fname, lname, mi FROM students";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(selectQuery);
            
            boolean hasRecords = false;
            while (resultSet.next()) {
                hasRecords = true;
                int id = resultSet.getInt("id");
                String fname = resultSet.getString("fname");
                String lname = resultSet.getString("lname");
                String mi = resultSet.getString("mi");
                
                System.out.println("ID: " + id + " | Last Name: " + lname + " | First Name: " + fname + " | Middle Initial: " + mi + ".");
            }
            
            if (!hasRecords) {
                System.out.println("(No students in database yet)");
            }
            
            resultSet.close();
            statement.close();
            
            System.out.println("\n=== Add New Student ===");
            System.out.print("Enter ID: ");
            int newId = scanner.nextInt();
            scanner.nextLine();
            
            System.out.print("Enter First Name: ");
            String newFname = scanner.nextLine();
            
            System.out.print("Enter Last Name: ");
            String newLname = scanner.nextLine();
            
            System.out.print("Enter Middle Initial: ");
            String newMi = scanner.nextLine();
            
            String insertQuery = "INSERT INTO students (id, fname, lname, mi) VALUES (?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery);
            preparedStatement.setInt(1, newId);
            preparedStatement.setString(2, newFname);
            preparedStatement.setString(3, newLname);
            preparedStatement.setString(4, newMi);
            
            int rowsInserted = preparedStatement.executeUpdate();
            
            if (rowsInserted > 0) {
                System.out.println("\n Student added successfully!");
            }
            
            preparedStatement.close();
            
            System.out.println("\n=== Updated Database ===");
            Statement statement2 = connection.createStatement();
            ResultSet resultSet2 = statement2.executeQuery(selectQuery);
            
            while (resultSet2.next()) {
                int id = resultSet2.getInt("id");
                String fname = resultSet2.getString("fname");
                String lname = resultSet2.getString("lname");
                String mi = resultSet2.getString("mi");
                
                System.out.println("ID: " + id + " | Name: " + fname + " " + mi + " " + lname);
            }
            
            resultSet2.close();
            statement2.close();
            connection.close();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
        
        scanner.close();
    }
}