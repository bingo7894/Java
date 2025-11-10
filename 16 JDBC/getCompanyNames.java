import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class getCompanyNames {
    public static List<String> fetchCompanyNames() {
        MySQL db = new MySQL();
        Connection con = db.getConnect();
        List<String> companyNames = new ArrayList<>();

        if (con == null) return companyNames;

        String sqlQuery = "SELECT name FROM company";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sqlQuery)) {
            while (rs.next()) {
                companyNames.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (con != null) con.close(); } catch (SQLException e) { e.printStackTrace(); }
        }

        return companyNames;
    }

    public static void main(String[] args) {
        List<String> names = fetchCompanyNames();
        System.out.println("Company Names:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}

