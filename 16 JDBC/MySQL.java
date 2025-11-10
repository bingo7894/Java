import java.sql.Connection;
import java.sql.DriverManager;


public class MySQL {

    public Connection getConnect() {
        Connection con = null;

        try {
            // สำหรับ MySQL Connector/J 8.x
            Class.forName("com.mysql.cj.jdbc.Driver");

            // URL สำหรับ Docker MySQL
            String url = "jdbc:mysql://localhost:4000/testdb?useSSL=false&serverTimezone=UTC";
            String username = "bingo";
            String password = "abcd1234";

            con = DriverManager.getConnection(url, username, password);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con; // ต้อง return connection
    }
}
