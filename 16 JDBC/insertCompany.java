import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Date;
import java.sql.Connection;

public class insertCompany {
    public static void main(String[] args) {
        MySQL db = new MySQL();
        Connection con = db.getConnect();

        if (con == null) {
            System.out.println("Connection failed.");
            return;
        }

        String sqlInsert = "INSERT INTO company(name, open_date, emp_total) VALUES (?, ?, ?)";
        PreparedStatement pstInsert = null;

        try {
            pstInsert = con.prepareStatement(sqlInsert);
            pstInsert.setString(1, "CDG65");

            long time = new Date().getTime();
            pstInsert.setDate(2, new java.sql.Date(time));

            pstInsert.setInt(3, 350);

            int result = pstInsert.executeUpdate();
            System.out.println(result + " row(s) inserted.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstInsert != null) {
                    pstInsert.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

            try {
                if (con != null) {
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
