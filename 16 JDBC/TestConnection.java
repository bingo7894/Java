import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:4000/testdb?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        String username = "bingo";
        String password = "abcd1234";

        try {
            // โหลด driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // สร้าง connection
            Connection conn = DriverManager.getConnection(url, username, password);

            System.out.println("Connected to Docker MySQL!");

            conn.close();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
