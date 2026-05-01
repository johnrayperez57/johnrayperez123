package st.anne;
import java.sql.Connection;
import java.sql.DriverManager;

public class mysql_connector {
    
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // This URL points to your specific database: maternal_child_db
            String url = "jdbc:mysql://localhost:3306/maternal_child_db";
            String username = "root"; 
            String password = "";     // Default XAMPP password is empty
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
        return conn;
    }
}